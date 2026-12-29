from __future__ import annotations

import json
from calendar import monthrange
from dataclasses import dataclass, field
from datetime import datetime, timedelta, timezone
from typing import Any


@dataclass
class PluginConfig:
    channels: list[str] = field(default_factory=list)
    date: str | None = None
    target_user: str | None = None
    quick_date_from: str | None = None
    quick_min_minutes: int = 1
    quick_max_minutes: int = 8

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
            quick_date_from=_optional_string(data.get("quick_date_from")),
            quick_min_minutes=_positive_int_or_default(
                data.get("quick_min_minutes"), 1
            ),
            quick_max_minutes=_positive_int_or_default(
                data.get("quick_max_minutes"), 8
            ),
        )

    def to_dict(self) -> dict[str, Any]:
        return {
            "channels": self.channels,
            "date": self.date,
            "target_user": self.target_user,
            "quick_date_from": self.quick_date_from,
            "quick_min_minutes": self.quick_min_minutes,
            "quick_max_minutes": self.quick_max_minutes,
        }


def _string_list(value: Any) -> list[str]:
    if not isinstance(value, list):
        return []
    return [item.strip() for item in value if isinstance(item, str) and item.strip()]


def _optional_string(value: Any) -> str | None:
    if not isinstance(value, str) or not value.strip():
        return None
    return value.strip()


def parse_positive_int(value: Any) -> int:
    try:
        parsed = int(str(value).strip())
    except (TypeError, ValueError) as exc:
        raise ValueError("Введите целое положительное число") from exc
    if parsed <= 0:
        raise ValueError("Значение должно быть больше нуля")
    return parsed


def _positive_int_or_default(value: Any, default: int) -> int:
    try:
        return parse_positive_int(value)
    except ValueError:
        return default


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


def quick_range_timestamps(
    date_from: str | None = None, now: datetime | None = None
) -> tuple[int, int]:
    end = now or datetime.now(timezone.utc)
    if end.tzinfo is None:
        end = end.replace(tzinfo=timezone.utc)
    else:
        end = end.astimezone(timezone.utc)
    if date_from:
        start = parse_date(date_from)
        if start > end:
            raise ValueError("Дата начала позже текущей даты")
    else:
        month_index = end.year * 12 + end.month - 2
        year, month_index = divmod(month_index, 12)
        month = month_index + 1
        day = min(end.day, monthrange(year, month)[1])
        start = end.replace(year=year, month=month, day=day)
    return int(start.timestamp()), int(end.timestamp())
