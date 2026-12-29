import importlib.util
import sys
import types
import unittest
from pathlib import Path
from unittest.mock import patch


class Setting:
    def __init__(self, **kwargs) -> None:
        self.__dict__.update(kwargs)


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


class Bulletin:
    def show_info(self, text) -> None:
        pass

    def show_error(self, text) -> None:
        pass


class MainMenuTests(unittest.TestCase):
    def test_settings_survive_command_registration_error(self) -> None:
        base_plugin = types.ModuleType("base_plugin")
        base_plugin.BasePlugin = BasePlugin
        ui = types.ModuleType("ui")
        ui_settings = types.ModuleType("ui.settings")
        ui_settings.Header = Setting
        ui_settings.Input = Setting
        ui_settings.Text = Setting
        zwylib = types.ModuleType("zwylib")
        zwylib.build_bulletin_helper = lambda name: Bulletin()
        zwylib.check_zwylib_version = lambda version: True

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

        self.assertTrue(settings)
        self.assertIn(
            "menu_channels",
            {getattr(setting, "key", None) for setting in settings},
        )


if __name__ == "__main__":
    unittest.main()
