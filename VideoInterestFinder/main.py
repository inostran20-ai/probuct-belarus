from __future__ import annotations

from typing import Any

from base_plugin import BasePlugin
from ui.settings import Header, Input, Text

from interest import extract_features, matches_interest
from storage import (
    PluginConfig,
    date_range_timestamps,
    dump_config,
    loads_config,
    split_menu_values,
)
from telegram import (
    fetch_channel_history,
    forward_messages,
    is_video_message,
    message_text,
    resolve_peer,
)

try:
    import zwylib
except Exception as exc:
    zwylib = None
    ZWYLIB_ERROR = exc
else:
    ZWYLIB_ERROR = None

PLUGIN_ID = "video_interest_finder"
PLUGIN_NAME = "Video Interest Finder"
REQUIRED_ZWYLIB_VERSION = "3.2.1"

try:
    bulletin = (
        zwylib.build_bulletin_helper(PLUGIN_NAME) if zwylib is not None else None
    )
except Exception:
    bulletin = None


def _zwylib_supported() -> bool:
    try:
        return bool(
            zwylib is not None
            and hasattr(zwylib, "check_zwylib_version")
            and zwylib.check_zwylib_version(REQUIRED_ZWYLIB_VERSION)
        )
    except Exception:
        return False


class VideoInterestFinderPlugin(BasePlugin):
    def on_plugin_load(self) -> None:
        self.ctx = None
        self.cfg = self._load_cfg()
        if not _zwylib_supported():
            self.logger.error(
                "ZwyLib %s or newer is required: %s",
                REQUIRED_ZWYLIB_VERSION,
                ZWYLIB_ERROR,
            )
            self._notify(
                f"Требуется ZwyLib {REQUIRED_ZWYLIB_VERSION} или новее",
                error=True,
            )
            return
        try:
            self.ctx = zwylib.plugin_context(PLUGIN_ID)
            dispatcher = self.ctx.dispatcher("/", commands_priority=10)
            dispatcher.register_command("addchannel")(self._command_add_channel)
            dispatcher.register_command("setdate")(self._command_set_date)
            dispatcher.register_command("addinterest")(self._command_add_interest)
            dispatcher.register_command("findvideos")(self._command_find_videos)
            dispatcher.register_command("settarget")(self._command_set_target)
        except Exception as exc:
            self.logger.error("Cannot register commands: %s", exc)
            self._notify("Команды ZwyLib недоступны, настройки работают.", error=True)
            return
        self.logger.info("%s loaded", PLUGIN_NAME)

    def on_plugin_unload(self) -> None:
        if self.ctx is not None:
            self.ctx.cancel_tasks()

    def _load_cfg(self) -> PluginConfig:
        try:
            raw = self.get_setting("cfg", "{}")
            return loads_config(raw)
        except (TypeError, ValueError) as exc:
            self.logger.warning("Cannot parse saved config: %s", exc)
            return PluginConfig()
        except Exception as exc:
            self.logger.warning("Cannot read saved config: %s", exc)
            return PluginConfig()

    def _save_cfg(self, sync_menu: bool = True) -> None:
        self.set_setting("cfg", dump_config(self.cfg), reload_settings=False)
        if not sync_menu:
            return
        menu_values = {
            "menu_channels": ", ".join(self.cfg.channels),
            "menu_interests": ", ".join(self.cfg.interests),
            "menu_date_from": self.cfg.date_from or "",
            "menu_date_to": self.cfg.date_to or "",
            "menu_target": self.cfg.target_user or "",
        }
        for key, value in menu_values.items():
            self.set_setting(key, value, reload_settings=False)

    def _notify(self, text: str, error: bool = False) -> None:
        try:
            if bulletin is not None:
                if error:
                    bulletin.show_error(text)
                else:
                    bulletin.show_info(text)
            elif error:
                self.logger.error(text)
            else:
                self.logger.info(text)
        except Exception as exc:
            self.logger.error("Cannot show notification: %s", exc)

    def create_settings(self) -> list[Any]:
        cfg = self._load_cfg()
        self.cfg = cfg
        return [
            Header(text=PLUGIN_NAME),
            Text(
                text="Поиск видео по Telegram-каналам",
                subtext="Заполните поля или используйте команды.",
                icon="msg_info",
            ),
            Input(
                key="menu_channels",
                text="Каналы",
                default=", ".join(cfg.channels),
                subtext="Через запятую: @channel1, @channel2",
                on_change=self._on_menu_channels_change,
            ),
            Input(
                key="menu_interests",
                text="Интересы",
                default=", ".join(cfg.interests),
                subtext="Примеры через запятую, не менее трёх",
                on_change=self._on_menu_interests_change,
            ),
            Input(
                key="menu_date_from",
                text="Дата начала",
                default=cfg.date_from or "",
                subtext="Формат YYYY-MM-DD, UTC",
                on_change=self._on_menu_date_from_change,
            ),
            Input(
                key="menu_date_to",
                text="Дата окончания",
                default=cfg.date_to or "",
                subtext="Формат YYYY-MM-DD, UTC",
                on_change=self._on_menu_date_to_change,
            ),
            Input(
                key="menu_target",
                text="Цель пересылки",
                default=cfg.target_user or "",
                subtext="@username, ID или пусто для Saved Messages",
                on_change=self._on_menu_target_change,
            ),
            Text(
                text="Команды",
                subtext=(
                    "/addchannel • /setdate • /addinterest • "
                    "/settarget • /findvideos"
                ),
                icon="msg_list",
            ),
        ]

    def _on_menu_channels_change(self, value: str) -> None:
        self.cfg.channels = split_menu_values(value)
        self._save_cfg(sync_menu=False)

    def _on_menu_interests_change(self, value: str) -> None:
        self.cfg.interests = split_menu_values(value)
        self._save_cfg(sync_menu=False)

    def _on_menu_date_from_change(self, value: str) -> None:
        self.cfg.date_from = value.strip() or None
        self._save_cfg(sync_menu=False)

    def _on_menu_date_to_change(self, value: str) -> None:
        self.cfg.date_to = value.strip() or None
        self._save_cfg(sync_menu=False)

    def _on_menu_target_change(self, value: str) -> None:
        self.cfg.target_user = value.strip() or None
        self._save_cfg(sync_menu=False)

    async def _command_add_channel(
        self, params: Any, account: int, channel: str
    ) -> None:
        channel = channel.strip()
        if not channel:
            self._notify("Использование: /addchannel @channel", error=True)
            return
        if channel not in self.cfg.channels:
            self.cfg.channels.append(channel)
            self._save_cfg()
        self._notify(f"Канал добавлен: {channel}")

    async def _command_set_date(
        self, params: Any, account: int, date_from: str, date_to: str
    ) -> None:
        try:
            date_range_timestamps(date_from, date_to)
        except ValueError as exc:
            self._notify(str(exc), error=True)
            return
        self.cfg.date_from = date_from
        self.cfg.date_to = date_to
        self._save_cfg()
        self._notify(f"Дата: {date_from} → {date_to}")

    async def _command_add_interest(
        self, params: Any, account: int, *samples: str
    ) -> None:
        interests = [
            part.strip()
            for sample in samples
            for part in sample.split(",")
            if part.strip()
        ]
        if len(interests) < 3:
            self._notify(
                "Нужно не менее 3 примеров: /addinterest \"пример 1\" "
                "\"пример 2\" \"пример 3\"",
                error=True,
            )
            return
        self.cfg.interests.extend(interests)
        self._save_cfg()
        self._notify(f"Интересы добавлены ({len(interests)} примеров)")

    async def _command_set_target(
        self, params: Any, account: int, target: str = ""
    ) -> None:
        target = target.strip()
        self.cfg.target_user = target or None
        self._save_cfg()
        self._notify(f"Цель: {target or 'Saved Messages'}")

    async def _command_find_videos(self, params: Any, account: int) -> None:
        if not self.cfg.channels:
            self._notify(
                "Сначала добавьте канал: /addchannel @channel", error=True
            )
            return
        if not self.cfg.date_from or not self.cfg.date_to:
            self._notify(
                "Сначала задайте даты: /setdate 2026-01-27 2026-01-28",
                error=True,
            )
            return
        if not self.cfg.interests:
            self._notify(
                "Сначала добавьте интересы: /addinterest ...", error=True
            )
            return
        try:
            date_from, date_to = date_range_timestamps(
                self.cfg.date_from, self.cfg.date_to
            )
        except ValueError as exc:
            self._notify(str(exc), error=True)
            return

        features = extract_features(self.cfg.interests)
        self._notify("Идёт поиск видео...")
        found: list[tuple[Any, list[Any]]] = []
        errors: list[str] = []
        for channel in self.cfg.channels:
            try:
                source_peer, messages = await fetch_channel_history(
                    account, channel, date_from, date_to
                )
                videos = [
                    message
                    for message in messages
                    if is_video_message(message)
                    and matches_interest(message_text(message), features)
                ]
                if videos:
                    found.append((source_peer, videos))
            except Exception as exc:
                self.logger.warning("Channel %s failed: %s", channel, exc)
                errors.append(f"{channel}: {exc}")

        if not found:
            if errors:
                self._notify(
                    "Не удалось прочитать каналы: " + "; ".join(errors),
                    error=True,
                )
            else:
                self._notify("Ничего не найдено.")
            return

        target = self.cfg.target_user or "saved"
        try:
            target_peer = await resolve_peer(account, target)
        except Exception as exc:
            self._notify(f"Цель не найдена: {exc}", error=True)
            return

        forwarded = 0
        for source_peer, videos in found:
            try:
                forwarded += await forward_messages(
                    account, source_peer, target_peer, videos
                )
            except Exception as exc:
                self.logger.warning("Forward failed: %s", exc)
                errors.append(str(exc))
        if forwarded:
            self._notify(f"Отправлено: {forwarded} видео")
        if errors:
            self._notify(
                "Часть видео не отправлена: " + "; ".join(errors), error=True
            )
