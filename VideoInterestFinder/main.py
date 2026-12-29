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
MIN_ZWYLIB_VERSION = "3.0.0"

try:
    bulletin = (
        zwylib.build_bulletin_helper(PLUGIN_NAME) if zwylib is not None else None
    )
except Exception:
    bulletin = None


def _zwylib_commands_available() -> bool:
    return bool(
        zwylib is not None
        and (
            hasattr(zwylib, "plugin_context")
            or hasattr(zwylib, "command_manager")
        )
    )


def _zwylib_async_available() -> bool:
    if zwylib is None or not hasattr(zwylib, "async_manager"):
        return False
    manager = zwylib.async_manager
    return hasattr(manager, "submit") or hasattr(manager, "run_task")


class VideoInterestFinderPlugin(BasePlugin):
    def on_plugin_load(self) -> None:
        self.ctx = None
        self.cfg = self._load_cfg()
        if not _zwylib_commands_available():
            self.logger.error("ZwyLib commands API is unavailable: %s", ZWYLIB_ERROR)
            self._notify("Настройки работают без команд.", error=True)
            return
        try:
            if hasattr(zwylib, "plugin_context"):
                self.ctx = zwylib.plugin_context(PLUGIN_ID)
                dispatcher = self.ctx.dispatcher("/", commands_priority=10)
            else:
                dispatcher = zwylib.command_manager.get_dispatcher(
                    PLUGIN_ID, "/", commands_priority=10
                )
            dispatcher.register_command("addchannel")(self._command_add_channel)
            dispatcher.register_command("setdate")(self._command_set_date)
            dispatcher.register_command("addinterest")(self._command_add_interest)
            dispatcher.register_command("findvideos")(self._command_find_videos)
            dispatcher.register_command("settarget")(self._command_set_target)
        except Exception as exc:
            self.logger.error("Cannot register commands: %s", exc)
            self._notify(
                "Настройки работают без команд.", error=True
            )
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
                text="Статус",
                subtext=self._menu_value("menu_status", "Готов"),
                red=self._menu_bool("menu_status_error"),
                icon="msg_info",
            ),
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
                text="Команды (дополнительно)",
                subtext=(
                    "/addchannel • /setdate • /addinterest • "
                    "/settarget • /findvideos"
                ),
                icon="msg_list",
            ),
            Text(
                text="Сохранить настройки",
                subtext="Применить значения полей выше",
                on_click=self._on_save_click,
            ),
            Text(
                text="Найти видео",
                subtext="Запустить поиск с текущими настройками",
                on_click=self._on_find_click,
                accent=True,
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

    def _set_status(self, text: str, error: bool = False) -> None:
        def update() -> None:
            self.set_setting("menu_status_error", error, reload_settings=False)
            self.set_setting("menu_status", text, reload_settings=True)

        try:
            from android_utils import run_on_ui_thread

            run_on_ui_thread(update)
        except Exception as exc:
            self.logger.warning("Cannot update status: %s", exc)
            try:
                update()
            except Exception as fallback_exc:
                self.logger.warning("Cannot update status directly: %s", fallback_exc)

    def _menu_value(self, key: str, default: str = "") -> str:
        try:
            value = self.get_setting(key, default)
        except Exception:
            value = default
        return str(value or "").strip()

    def _menu_bool(self, key: str, default: bool = False) -> bool:
        try:
            return bool(self.get_setting(key, default))
        except Exception:
            return default

    def _apply_menu_settings(self) -> None:
        self.cfg.channels = split_menu_values(
            self._menu_value("menu_channels", ", ".join(self.cfg.channels))
        )
        self.cfg.interests = split_menu_values(
            self._menu_value("menu_interests", ", ".join(self.cfg.interests))
        )
        self.cfg.date_from = (
            self._menu_value("menu_date_from", self.cfg.date_from or "") or None
        )
        self.cfg.date_to = (
            self._menu_value("menu_date_to", self.cfg.date_to or "") or None
        )
        self.cfg.target_user = (
            self._menu_value("menu_target", self.cfg.target_user or "") or None
        )
        self._save_cfg(sync_menu=False)

    def _selected_account(self) -> int:
        try:
            from client_utils import get_selected_account

            account = get_selected_account()
            if account is not None:
                return account
        except Exception as exc:
            self.logger.warning("Cannot get selected account helper: %s", exc)
        from org.telegram.messenger import UserConfig

        return UserConfig.selectedAccount

    def _on_save_click(self, view: Any) -> None:
        try:
            self._apply_menu_settings()
        except Exception as exc:
            self._set_status(f"Не удалось сохранить: {exc}", error=True)
            return
        if bool(self.cfg.date_from) != bool(self.cfg.date_to):
            self._set_status("Укажите обе даты", error=True)
            return
        if self.cfg.date_from and self.cfg.date_to:
            try:
                date_range_timestamps(self.cfg.date_from, self.cfg.date_to)
            except ValueError as exc:
                self._set_status(str(exc), error=True)
                return
        self._set_status("Настройки сохранены")
        self._notify("Настройки сохранены")

    def _submit_task(self, coro):
        manager = zwylib.async_manager
        if hasattr(manager, "submit"):
            try:
                return manager.submit(coro, owner=PLUGIN_ID)
            except TypeError:
                return manager.submit(coro)
        if hasattr(manager, "run_task"):
            return manager.run_task(coro)
        raise RuntimeError("ZwyLib async task API is unavailable")

    def _on_find_click(self, view: Any) -> None:
        try:
            self._apply_menu_settings()
        except Exception as exc:
            self._set_status(
                f"Не удалось применить настройки: {exc}", error=True
            )
            return
        if not _zwylib_async_available():
            self._set_status(
                f"Для поиска нужна ZwyLib {MIN_ZWYLIB_VERSION}+",
                error=True,
            )
            return
        if getattr(self, "_search_running", False):
            self._set_status("Поиск уже выполняется")
            return
        try:
            account = self._selected_account()
        except Exception as exc:
            self._set_status(
                f"Не удалось определить аккаунт: {exc}", error=True
            )
            return
        self._search_running = True
        self._set_status("Запуск поиска...")
        try:
            self._submit_task(self._run_settings_find(account))
        except Exception as exc:
            self._search_running = False
            self._set_status(
                f"Не удалось запустить поиск: {exc}", error=True
            )

    async def _run_settings_find(self, account: int) -> None:
        try:
            await self._command_find_videos(None, account)
        except Exception as exc:
            self._set_status(f"Ошибка поиска: {exc}", error=True)
        finally:
            self._search_running = False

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
                "Добавьте канал в настройках плагина",
                error=True,
            )
            self._set_status("Добавьте канал в настройках", error=True)
            return
        if not self.cfg.date_from or not self.cfg.date_to:
            self._notify(
                "Укажите обе даты в настройках",
                error=True,
            )
            self._set_status("Укажите даты в настройках", error=True)
            return
        if not self.cfg.interests:
            self._notify("Добавьте интересы в настройках", error=True)
            self._set_status(
                "Добавьте интересы в настройках", error=True
            )
            return
        try:
            date_from, date_to = date_range_timestamps(
                self.cfg.date_from, self.cfg.date_to
            )
        except ValueError as exc:
            self._notify(str(exc), error=True)
            self._set_status(str(exc), error=True)
            return

        features = extract_features(self.cfg.interests)
        self._notify("Идёт поиск видео...")
        self._set_status(f"Поиск: 0/{len(self.cfg.channels)}")
        found: list[tuple[Any, list[Any]]] = []
        errors: list[str] = []
        for index, channel in enumerate(self.cfg.channels, start=1):
            self._set_status(f"Поиск: {index}/{len(self.cfg.channels)} — {channel}")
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
                self._set_status("Не удалось прочитать каналы", error=True)
            else:
                self._notify("Ничего не найдено.")
                self._set_status("Ничего не найдено")
            return

        target = self.cfg.target_user or "saved"
        self._set_status("Поиск завершён, подготовка пересылки...")
        try:
            target_peer = await resolve_peer(account, target)
        except Exception as exc:
            self._notify(f"Цель не найдена: {exc}", error=True)
            self._set_status(f"Цель не найдена: {exc}", error=True)
            return

        forwarded = 0
        for source_peer, videos in found:
            self._set_status(f"Отправка видео: {forwarded}")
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
        self._set_status(
            f"Готово: отправлено {forwarded} видео", error=bool(errors)
        )
