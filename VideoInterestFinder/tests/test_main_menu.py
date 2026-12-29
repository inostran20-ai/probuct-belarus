import asyncio
import importlib.util
import sys
import types
import unittest
from pathlib import Path
from unittest.mock import patch


class Setting:
    def __init__(self, **kwargs) -> None:
        self.__dict__.update(kwargs)


class MenuItemData:
    def __init__(self, **kwargs) -> None:
        self.__dict__.update(kwargs)


class MenuItemType:
    MAIN_MENU = "main_menu"
    CHAT_ACTION_MENU = "chat_action_menu"


class Logger:
    def info(self, *args) -> None:
        pass

    def warning(self, *args) -> None:
        pass

    def error(self, *args) -> None:
        pass


class BasePlugin:
    def __init__(self) -> None:
        self.settings = {}
        self.logger = Logger()

    def get_setting(self, key, default=None):
        return self.settings.get(key, default)

    def set_setting(self, key, value, reload_settings=False) -> None:
        self.settings[key] = value

    def add_menu_item(self, item):
        self.menu_item = item
        return item.item_id

    def remove_menu_item(self, item_id) -> bool:
        return True


class Bulletin:
    def show_info(self, text) -> None:
        pass

    def show_error(self, text) -> None:
        pass


class AsyncManager:
    def __init__(self) -> None:
        self.owners = []

    def submit(self, coro, owner=None) -> None:
        self.owners.append(owner)
        coro.close()


class LegacyAsyncManager:
    def __init__(self) -> None:
        self.calls = 0

    def run_task(self, coro) -> None:
        self.calls += 1
        coro.close()


class MainMenuTests(unittest.TestCase):
    def test_settings_survive_command_registration_error(self) -> None:
        base_plugin = types.ModuleType("base_plugin")
        base_plugin.BasePlugin = BasePlugin
        base_plugin.MenuItemData = MenuItemData
        base_plugin.MenuItemType = MenuItemType
        ui = types.ModuleType("ui")
        ui_settings = types.ModuleType("ui.settings")
        ui_settings.Header = Setting
        ui_settings.Input = Setting
        ui_settings.Text = Setting
        zwylib = types.ModuleType("zwylib")
        zwylib.build_bulletin_helper = lambda name: Bulletin()

        def fail_context(plugin_id):
            raise RuntimeError("command registration failed")

        zwylib.plugin_context = fail_context
        modules = {
            "base_plugin": base_plugin,
            "ui": ui,
            "ui.settings": ui_settings,
            "zwylib": zwylib,
        }
        main_path = Path(__file__).resolve().parents[1] / "main.py"
        with patch.dict(sys.modules, modules):
            spec = importlib.util.spec_from_file_location(
                "video_interest_finder_main_test", main_path
            )
            module = importlib.util.module_from_spec(spec)
            spec.loader.exec_module(module)
            plugin = module.VideoInterestFinderPlugin()
            plugin.on_plugin_load()
            settings = plugin.create_settings()
            async_manager = AsyncManager()
            zwylib.async_manager = async_manager
            plugin._selected_account = lambda: 0
            plugin._set_status = lambda *args, **kwargs: None
            plugin._on_find_click(None)

        self.assertTrue(settings)
        self.assertEqual(plugin._menu_item_id, "video_interest_finder_quick_search")
        self.assertEqual(plugin.menu_item.menu_type, "chat_action_menu")
        self.assertEqual(async_manager.owners, [module.PLUGIN_ID])
        self.assertIn(
            "menu_channels",
            {getattr(setting, "key", None) for setting in settings},
        )
        self.assertIn(
            "Найти видео",
            {getattr(setting, "text", None) for setting in settings},
        )
        self.assertIn(
            "Выберите дату",
            {getattr(setting, "text", None) for setting in settings},
        )
        self.assertNotIn(
            "Интересы",
            {getattr(setting, "text", None) for setting in settings},
        )
        plugin.settings.update(
            {
                "menu_channels": "@one, @two",
                "menu_target": "@target",
            }
        )
        plugin.cfg.date = "2026-01-01"
        plugin._apply_menu_settings()
        self.assertEqual(plugin.cfg.channels, ["@one", "@two"])
        self.assertEqual(plugin.cfg.target_user, "@target")
        plugin._on_calendar_date(2026, 0, 15)
        self.assertEqual(plugin.cfg.date, "2026-01-15")
        legacy_manager = LegacyAsyncManager()
        zwylib.async_manager = legacy_manager
        plugin._search_running = False
        plugin._on_find_click(None)
        self.assertEqual(legacy_manager.calls, 1)

        calls = {}

        async def fake_fetch(account, channel, date_from, date_to):
            calls["date_range"] = (date_from, date_to)
            return "source", ["video"]

        async def fake_resolve(account, target):
            return "target"

        async def fake_forward(account, source, target, videos):
            calls["forwarded"] = len(videos)
            return len(videos)

        module.fetch_channel_history = fake_fetch
        module.is_video_message = lambda message: True
        module.resolve_peer = fake_resolve
        module.forward_messages = fake_forward
        plugin.cfg.channels = ["@one"]
        plugin.cfg.date = "2026-01-15"
        asyncio.run(plugin._command_find_videos(None, 0))
        self.assertEqual(calls["forwarded"], 1)
        self.assertEqual(calls["date_range"][1] - calls["date_range"][0], 86400)

        quick_calls = {}

        def fake_quick_range(date_from):
            quick_calls["date_from"] = date_from
            return 100, 200

        def fake_duration_filter(messages, min_seconds, max_seconds):
            quick_calls["duration"] = (min_seconds, max_seconds)
            return messages

        module.quick_range_timestamps = fake_quick_range
        module.filter_videos_by_duration = fake_duration_filter
        plugin.cfg.quick_date_from = "2026-01-01"
        plugin.cfg.quick_min_minutes = 2
        plugin.cfg.quick_max_minutes = 5
        asyncio.run(plugin._find_videos(0, quick=True))
        self.assertEqual(quick_calls["date_from"], "2026-01-01")
        self.assertEqual(quick_calls["duration"], (120, 300))

        captured = {}
        plugin._start_search = lambda **kwargs: captured.update(kwargs)
        plugin._on_menu_quick_search(
            {"account": 0, "dialog_id": -1000000000123}
        )
        self.assertEqual(captured["source"], "-1000000000123")
        self.assertTrue(captured["quick"])


if __name__ == "__main__":
    unittest.main()
