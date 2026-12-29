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


class BulletinHelper:
    infos = []
    errors = []

    @classmethod
    def show_info(cls, text) -> None:
        cls.infos.append(text)

    @classmethod
    def show_error(cls, text) -> None:
        cls.errors.append(text)


def load_main():
    base_plugin = types.ModuleType("base_plugin")
    base_plugin.BasePlugin = BasePlugin
    base_plugin.MenuItemData = MenuItemData
    base_plugin.MenuItemType = MenuItemType
    ui = types.ModuleType("ui")
    ui_settings = types.ModuleType("ui.settings")
    ui_settings.Header = Setting
    ui_settings.Input = Setting
    ui_settings.Text = Setting
    ui_bulletin = types.ModuleType("ui.bulletin")
    ui_bulletin.BulletinHelper = BulletinHelper
    modules = {
        "base_plugin": base_plugin,
        "ui": ui,
        "ui.settings": ui_settings,
        "ui.bulletin": ui_bulletin,
    }
    main_path = Path(__file__).resolve().parents[1] / "main.py"
    with patch.dict(sys.modules, modules):
        spec = importlib.util.spec_from_file_location(
            "video_interest_finder_main_test", main_path
        )
        module = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(module)
    return module


class MainMenuTests(unittest.TestCase):
    def test_menu_settings_and_calendar(self) -> None:
        module = load_main()
        plugin = module.VideoInterestFinderPlugin()
        plugin.on_plugin_load()
        plugin._set_status = lambda *args, **kwargs: None
        BulletinHelper.infos.clear()
        BulletinHelper.errors.clear()
        plugin._notify("ready")
        plugin._notify("bad", error=True)
        self.assertIn("ready", BulletinHelper.infos)
        self.assertIn("bad", BulletinHelper.errors)

        self.assertEqual(plugin._menu_item_id, "video_interest_finder_quick_search")
        self.assertEqual(plugin.menu_item.menu_type, "chat_action_menu")
        settings = plugin.create_settings()
        keys = {getattr(setting, "key", None) for setting in settings}
        self.assertIn("menu_channels", keys)
        self.assertIn("menu_quick_min_minutes", keys)
        self.assertNotIn("menu_interests", keys)

        calls = []
        plugin._start_search = lambda **kwargs: calls.append(kwargs)
        plugin._on_find_click(None)
        plugin._on_quick_find_click(None)
        self.assertFalse(calls[0]["quick"])
        self.assertTrue(calls[1]["quick"])

        plugin.settings.update(
            {
                "menu_channels": "@one, @two",
                "menu_target": "@target",
                "menu_quick_min_minutes": "2",
                "menu_quick_max_minutes": "5",
            }
        )
        plugin._apply_menu_settings()
        self.assertEqual(plugin.cfg.channels, ["@one", "@two"])
        self.assertEqual(plugin.cfg.quick_min_minutes, 2)
        self.assertEqual(plugin.cfg.quick_max_minutes, 5)

        plugin._on_calendar_date(2026, 0, 15)
        self.assertEqual(plugin.cfg.date, "2026-01-15")
        plugin._on_calendar_date(2026, 1, 20, "quick_date_from")
        self.assertEqual(plugin.cfg.quick_date_from, "2026-02-20")

    def test_quick_search_uses_current_peer_and_duration(self) -> None:
        module = load_main()
        plugin = module.VideoInterestFinderPlugin()
        plugin.on_plugin_load()
        plugin._set_status = lambda *args, **kwargs: None
        calls = {}

        async def fake_fetch(account, peer, date_from, date_to):
            calls["peer"] = peer
            return ["video"]

        async def fake_resolve(account, target):
            return "target-peer"

        async def fake_forward(account, source, target, videos):
            calls["forwarded"] = len(videos)
            return len(videos)

        def fake_duration(messages, min_seconds, max_seconds):
            calls["duration"] = (min_seconds, max_seconds)
            return messages

        module.fetch_history = fake_fetch
        module.is_video_message = lambda message: True
        module.filter_videos_by_duration = fake_duration
        module.resolve_peer = fake_resolve
        module.forward_messages = fake_forward
        plugin.cfg.quick_date_from = "2026-01-01"
        plugin.cfg.quick_min_minutes = 2
        plugin.cfg.quick_max_minutes = 5

        asyncio.run(
            plugin._find_videos(
                0,
                quick=True,
                source_peer="current-peer",
                source_label="-1000000000123",
            )
        )

        self.assertEqual(calls["peer"], "current-peer")
        self.assertEqual(calls["duration"], (120, 300))
        self.assertEqual(calls["forwarded"], 1)

    def test_menu_callback_passes_current_chat_peer(self) -> None:
        module = load_main()
        plugin = module.VideoInterestFinderPlugin()
        plugin.on_plugin_load()
        plugin._set_status = lambda *args, **kwargs: None
        module.peer_from_menu_context = lambda context, account: "current-peer"
        module.menu_source_label = lambda context: "-1000000000123"
        calls = []
        plugin._start_search = lambda **kwargs: calls.append(kwargs)

        plugin._on_menu_quick_search({"account": 0, "dialog_id": -1000000000123})

        self.assertEqual(calls[0]["source_peer"], "current-peer")
        self.assertEqual(calls[0]["source_label"], "-1000000000123")
        self.assertTrue(calls[0]["quick"])


if __name__ == "__main__":
    unittest.main()
