import json
import unittest
from datetime import datetime, timezone

from storage import (
    PluginConfig,
    day_timestamps,
    dump_config,
    loads_config,
    parse_date,
    quick_range_timestamps,
    split_menu_values,
)


class StorageTests(unittest.TestCase):
    def test_config_round_trip(self) -> None:
        config = PluginConfig(
            channels=["@channel"],
            date="2026-01-27",
            target_user="@target",
            quick_date_from="2026-01-01",
            quick_min_minutes=2,
            quick_max_minutes=5,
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

    def test_quick_range_subtracts_calendar_month(self) -> None:
        now = datetime(2026, 3, 31, 12, tzinfo=timezone.utc)

        start, end = quick_range_timestamps(None, now)

        expected = datetime(2026, 2, 28, 12, tzinfo=timezone.utc)
        self.assertEqual(start, int(expected.timestamp()))
        self.assertEqual(end, int(now.timestamp()))
        selected_start, _ = quick_range_timestamps("2026-01-15", now)
        self.assertEqual(
            selected_start, int(parse_date("2026-01-15").timestamp())
        )

    def test_menu_values_are_trimmed_and_empty_values_are_removed(self) -> None:
        self.assertEqual(
            split_menu_values(" @channel, , @example\n@third "),
            ["@channel", "@example", "@third"],
        )


if __name__ == "__main__":
    unittest.main()
