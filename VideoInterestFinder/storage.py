from __future__ import annotations

import json
from dataclasses import dataclass, field
from datetime import datetime, timedelta, timezone
from typing import Any


@dataclass
class PluginConfig:
    channels: list[str] = field(default_factory=list)
    date_from: str | None = None
    date_to: str | None = None
    interests: list[str] = field(default_factory=list)
    target_user: str | None = None

    @classmethod
    def from_dict(cls, data: Any) -> PluginConfig:
        if not isinstance(data, dict):
            return cls()
        return cls(
            channels=_string_list(data.get("channels")),
            date_from=_optional_string(data.get("date_from")),
            date_to=_optional_string(data.get("date_to")),
            interests=_string_list(data.get("interests")),
            target_user=_optional_string(data.get("target_user")),
        )

    def to_dict(self) -> dict[str, Any]:
        return {
            "channels": self.channels,
            "date_from": self.date_from,
            "date_to": self.date_to,
            "interests": self.interests,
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


def date_range_timestamps(date_from: str, date_to: str) -> tuple[int, int]:
    start = parse_date(date_from)
    end = parse_date(date_to)
    if start > end:
        raise ValueError(
            "Дата начала не может быть позже даты окончания"
        )
    return int(start.timestamp()), int((end + timedelta(days=1)).timestamp())
