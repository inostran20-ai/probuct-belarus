from __future__ import annotations

import json
from dataclasses import dataclass, field
from datetime import datetime, timedelta, timezone
from typing import Any


@dataclass
class PluginConfig:
    channels: list[str] = field(default_factory=list)
    date: str | None = None
    target_user: str | None = None

    @classmethod
    def from_dict(cls, data: Any) -> PluginConfig:
        if not isinstance(data, dict):
            return cls()
        return cls(
            channels=_string_list(data.get("channels")),
            date=_optional_string(data.get("date")) or _optional_string(
                data.get("date_from")
            ),
            target_user=_optional_string(data.get("target_user")),
        )

    def to_dict(self) -> dict[str, Any]:
        return {
            "channels": self.channels,
            "date": self.date,
            "target_user": self.target_user,
        }


def _string_list(value: Any) -> list[str]:
    if not isinstance(value, list):
        return []
    return [item.strip() for item in value if isinstance(item, str) and item.strip()]


def _optional_string(value: Any) -> str | None:
    if not isinstance(value, str) or not value.strip():
        return None
    return value.strip()


def loads_config(raw: str) -> PluginConfig:
    return PluginConfig.from_dict(json.loads(raw))


def dump_config(config: PluginConfig) -> str:
    return json.dumps(config.to_dict(), ensure_ascii=False)


def split_menu_values(value: str) -> list[str]:
    normalized = value.replace("\n", ",")
    return [part.strip() for part in normalized.split(",") if part.strip()]


def parse_date(value: str) -> datetime:
    try:
        parsed = datetime.strptime(value, "%Y-%m-%d")
    except ValueError as exc:
        raise ValueError("Дата должна быть в формате YYYY-MM-DD") from exc
    return parsed.replace(tzinfo=timezone.utc)


def day_timestamps(value: str) -> tuple[int, int]:
    start = parse_date(value)
    return int(start.timestamp()), int((start + timedelta(days=1)).timestamp())
