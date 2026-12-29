import json
import unittest

from storage import (
    PluginConfig,
    day_timestamps,
    dump_config,
    loads_config,
    parse_date,
    split_menu_values,
)


class StorageTests(unittest.TestCase):
    def test_config_round_trip(self) -> None:
        config = PluginConfig(
            channels=["@channel"],
            date="2026-01-27",
            target_user="@target",
        )

        restored = loads_config(dump_config(config))

        self.assertEqual(restored, config)
        self.assertEqual(json.loads(dump_config(config))["channels"], ["@channel"])

    def test_invalid_json_raises(self) -> None:
        with self.assertRaises(ValueError):
            loads_config("not json")

    def test_legacy_date_from_becomes_calendar_date(self) -> None:
        config = loads_config(
            json.dumps(
                {
                    "channels": ["@channel"],
                    "date_from": "2026-01-27",
                    "date_to": "2026-01-28",
                    "interests": ["обзор"],
                }
            )
        )

        self.assertEqual(config.date, "2026-01-27")
        self.assertEqual(config.channels, ["@channel"])

    def test_day_uses_exclusive_end(self) -> None:
        start, end = day_timestamps("2026-01-27")

        self.assertEqual(parse_date("2026-01-27").timestamp(), start)
        self.assertEqual(end - start, 24 * 60 * 60)

    def test_invalid_date_is_rejected(self) -> None:
        with self.assertRaises(ValueError):
            day_timestamps("27-01-2026")

    def test_menu_values_are_trimmed_and_empty_values_are_removed(self) -> None:
        self.assertEqual(
            split_menu_values(" @channel, , @example\n@third "),
            ["@channel", "@example", "@third"],
        )


if __name__ == "__main__":
    unittest.main()
