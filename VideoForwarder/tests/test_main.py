import importlib.util
import sys
import types
import unittest
from pathlib import Path
from types import SimpleNamespace
from unittest.mock import patch


class Logger:
    def __init__(self):
        self.infos = []
        self.warnings = []
        self.errors = []

    def info(self, text):
        self.infos.append(text)

    def warning(self, text):
        self.warnings.append(text)

    def error(self, text):
        self.errors.append(text)


class BasePlugin:
    def __init__(self):
        self.settings = {}
        self.logger = Logger()
        self.menu_item = None
        self.removed_menu_item = None

    def get_setting(self, key, default=None):
        return self.settings.get(key, default)

    def add_menu_item(self, item):
        self.menu_item = item
        return "video_forwarder_menu"

    def remove_menu_item(self, item_id):
        self.removed_menu_item = item_id


class MenuItemData:
    def __init__(self, **kwargs):
        self.__dict__.update(kwargs)


class MenuItemType:
    CHAT_ACTION_MENU = "chat_action_menu"


class Input:
    def __init__(self, **kwargs):
        self.__dict__.update(kwargs)


def load_main():
    base_plugin = types.ModuleType("base_plugin")
    base_plugin.BasePlugin = BasePlugin
    base_plugin.MenuItemData = MenuItemData
    base_plugin.MenuItemType = MenuItemType
    client_utils = types.ModuleType("client_utils")
    client_utils.get_messages_controller = lambda: None
    client_utils.send_message = lambda data: None
    ui = types.ModuleType("ui")
    ui_settings = types.ModuleType("ui.settings")
    ui_settings.Input = Input
    modules = {
        "base_plugin": base_plugin,
        "client_utils": client_utils,
        "ui": ui,
        "ui.settings": ui_settings,
    }
    main_path = Path(__file__).resolve().parents[1] / "main.py"
    with patch.dict(sys.modules, modules):
        spec = importlib.util.spec_from_file_location(
            "video_forwarder_main_test", main_path
        )
        module = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(module)
    return module


def video_message(duration, mime_type="video/mp4"):
    document = SimpleNamespace(mime_type=mime_type, duration=duration)
    return SimpleNamespace(media=SimpleNamespace(document=document))


class Controller:
    def __init__(self, messages):
        self.messages = messages
        self.calls = []

    def getMessages(self, chat_id, limit):
        self.calls.append((chat_id, limit))
        return self.messages


class VideoForwarderTests(unittest.TestCase):
    def setUp(self):
        self.module = load_main()
        self.plugin = self.module.VideoForwarderPlugin()

    def test_menu_and_settings_are_registered(self):
        self.plugin.on_plugin_load()

        self.assertEqual(self.plugin.menu_item.menu_type, "chat_action_menu")
        self.assertEqual(self.plugin.menu_item.text, "Переслать видео")
        settings = {
            setting.key: setting for setting in self.plugin.create_settings()
        }
        self.assertEqual(
            set(settings), {"target_user_id", "min_duration", "max_duration"}
        )
        self.assertEqual(settings["target_user_id"].default, "8471834313")
        self.assertEqual(settings["min_duration"].default, "60")
        self.assertEqual(settings["max_duration"].default, "540")

        self.plugin.on_plugin_unload()
        self.assertEqual(self.plugin.removed_menu_item, "video_forwarder_menu")
        self.assertIsNone(self.plugin.menu_item_id)

    def test_forwards_first_video_in_duration_range(self):
        messages = [
            SimpleNamespace(media=None),
            video_message(30),
            video_message(120),
            video_message(600),
        ]
        controller = Controller(messages)
        sent = []
        self.module.get_messages_controller = lambda: controller
        self.module.send_message = sent.append
        self.plugin.settings.update(
            {"target_user_id": "12345", "min_duration": "60", "max_duration": "540"}
        )

        self.plugin._on_menu_click({"chatId": -1000000000123})

        self.assertEqual(controller.calls, [(-1000000000123, 10)])
        self.assertEqual(
            sent,
            [{"peer": 12345, "message": "", "replyToMsg": messages[2]}],
        )

    def test_uses_dialog_id_and_reports_when_nothing_matches(self):
        controller = Controller([video_message(30), video_message(600)])
        sent = []
        self.module.get_messages_controller = lambda: controller
        self.module.send_message = sent.append

        self.plugin._on_menu_click({"dialog_id": -3277960234})

        self.assertEqual(controller.calls, [(-3277960234, 10)])
        self.assertEqual(sent, [])
        self.assertIn("Подходящих видео не найдено", self.plugin.logger.infos)

    def test_invalid_settings_are_reported_without_forwarding(self):
        sent = []
        self.module.send_message = sent.append
        self.plugin.settings["min_duration"] = "not-a-number"

        self.plugin._on_menu_click({"chatId": -1000000000123})

        self.assertEqual(sent, [])
        self.assertEqual(len(self.plugin.logger.errors), 1)

    def test_missing_chat_id_does_not_call_controller(self):
        self.module.get_messages_controller = lambda: self.fail(
            "Controller must not be requested"
        )

        self.plugin._on_menu_click({})

        self.assertIn("Не удалось определить ID канала", self.plugin.logger.warnings)


if __name__ == "__main__":
    unittest.main()
