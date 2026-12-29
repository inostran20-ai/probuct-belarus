from __future__ import annotations

from datetime import datetime, timezone
from typing import Any

from base_plugin import BasePlugin
from ui.settings import Header, Input, Text

try:
    from base_plugin import MenuItemData, MenuItemType
except Exception:
    MenuItemData = None
    MenuItemType = None

from storage import (
    PluginConfig,
    day_timestamps,
    dump_config,
    loads_config,
    parse_date,
    parse_positive_int,
    quick_range_timestamps,
    split_menu_values,
)
from telegram import (
    fetch_channel_history,
    filter_videos_by_duration,
    format_error,
    forward_messages,
    is_video_message,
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
        self._calendar_listener = None
        self._search_running = False
        self._menu_item_id = None
        self._register_menu_item()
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
            dispatcher.register_command("findvideos")(self._command_find_videos)
            dispatcher.register_command("settarget")(self._command_set_target)
        except Exception as exc:
            self.logger.error("Cannot register commands: %s", exc)
            self._notify("Настройки работают без команд.", error=True)
            return
        self.logger.info("%s loaded", PLUGIN_NAME)

    def on_plugin_unload(self) -> None:
        if getattr(self, "_menu_item_id", None):
            try:
                self.remove_menu_item(self._menu_item_id)
            except Exception as exc:
                self.logger.warning("Cannot remove quick search menu item: %s", exc)
            self._menu_item_id = None
        if self.ctx is not None:
            self.ctx.cancel_tasks()

    def _register_menu_item(self) -> None:
        if MenuItemData is None or MenuItemType is None:
            return
        try:
            self._menu_item_id = self.add_menu_item(
                MenuItemData(
                    menu_type=MenuItemType.CHAT_ACTION_MENU,
                    text="Быстрый поиск",
                    subtext="Видео из открытого чата",
                    icon="msg_plugins",
                    item_id=f"{PLUGIN_ID}_quick_search",
                    on_click=self._on_menu_quick_search,
                    priority=10,
                )
            )
        except Exception as exc:
            self.logger.warning("Cannot register quick search menu item: %s", exc)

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
            "menu_target": self.cfg.target_user or "",
            "menu_quick_min_minutes": str(self.cfg.quick_min_minutes),
            "menu_quick_max_minutes": str(self.cfg.quick_max_minutes),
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
                subtext=(
                    "Выберите каналы, дату в календаре и цель."
                ),
                icon="msg_info",
            ),
            Input(
                key="menu_channels",
                text="Каналы",
                default=", ".join(cfg.channels),
                subtext="Через запятую: @channel1, @channel2",
                on_change=self._on_menu_channels_change,
            ),
            Text(
                text=cfg.date or "Выберите дату",
                subtext="Календарь, UTC",
                icon="msg_calendar",
                on_click=self._on_calendar_click,
            ),
            Input(
                key="menu_target",
                text="Цель пересылки",
                default=cfg.target_user or "",
                subtext="@username, ID или пусто для Saved Messages",
                on_change=self._on_menu_target_change,
            ),
            Header(text="Быстрый поиск"),
            Text(
                text=cfg.quick_date_from or "Дата начала",
                subtext="Календарь; по умолчанию последний месяц",
                icon="msg_calendar",
                on_click=self._on_quick_calendar_click,
            ),
            Input(
                key="menu_quick_min_minutes",
                text="Минимальная длительность, минут",
                default=str(cfg.quick_min_minutes),
                subtext="По умолчанию: 1 минута",
                on_change=self._on_menu_quick_min_minutes_change,
            ),
            Input(
                key="menu_quick_max_minutes",
                text="Максимальная длительность, минут",
                default=str(cfg.quick_max_minutes),
                subtext="По умолчанию: 8 минут",
                on_change=self._on_menu_quick_max_minutes_change,
            ),
            Text(
                text="Команды (дополнительно)",
                subtext="/addchannel • /settarget • /findvideos",
                icon="msg_list",
            ),
            Text(
                text="Сохранить настройки",
                subtext="Применить значения полей выше",
                on_click=self._on_save_click,
            ),
            Text(
                text="Найти видео",
                subtext="Найти все видео за выбранный день",
                on_click=self._on_find_click,
                accent=True,
            ),
            Text(
                text="Быстрый поиск",
                subtext=(
                    f"с {cfg.quick_date_from or 'последнего месяца'}, "
                    f"{cfg.quick_min_minutes}–{cfg.quick_max_minutes} мин"
                ),
                on_click=self._on_quick_find_click,
                accent=True,
            ),
        ]

    def _on_menu_channels_change(self, value: str) -> None:
        self.cfg.channels = split_menu_values(value)
        self._save_cfg(sync_menu=False)

    def _on_menu_target_change(self, value: str) -> None:
        self.cfg.target_user = value.strip() or None
        self._save_cfg(sync_menu=False)

    def _set_quick_value(self, field: str, value: str, label: str) -> None:
        try:
            parsed = parse_positive_int(value)
        except ValueError as exc:
            self._set_status(f"{label}: {exc}", error=True)
            return
        setattr(self.cfg, field, parsed)
        self._save_cfg(sync_menu=False)

    def _on_menu_quick_min_minutes_change(self, value: str) -> None:
        self._set_quick_value(
            "quick_min_minutes", value, "Минимальная длительность"
        )

    def _on_menu_quick_max_minutes_change(self, value: str) -> None:
        self._set_quick_value(
            "quick_max_minutes", value, "Максимальная длительность"
        )

    def _calendar_initial_date(self, target: str = "date") -> tuple[int, int, int]:
        value = (
            self.cfg.quick_date_from
            if target == "quick_date_from"
            else self.cfg.date
        )
        if value:
            try:
                parsed = parse_date(value)
                return parsed.year, parsed.month - 1, parsed.day
            except ValueError:
                pass
        if target == "quick_date_from":
            start, _ = quick_range_timestamps(None)
            parsed = datetime.fromtimestamp(start, timezone.utc)
            return parsed.year, parsed.month - 1, parsed.day
        now = datetime.now(timezone.utc)
        return now.year, now.month - 1, now.day

    def _on_calendar_click(self, view: Any) -> None:
        self._show_calendar("date")

    def _on_quick_calendar_click(self, view: Any) -> None:
        self._show_calendar("quick_date_from")

    def _show_calendar(self, target: str) -> None:
        try:
            from android.app import DatePickerDialog
            from client_utils import get_last_fragment
            from java import dynamic_proxy

            fragment = get_last_fragment()
            activity = fragment.getParentActivity() if fragment else None
            if activity is None:
                raise RuntimeError("Activity is unavailable")
            plugin = self

            class DateSetListener(dynamic_proxy(DatePickerDialog.OnDateSetListener)):
                def __init__(self) -> None:
                    super().__init__()

                def onDateSet(
                    self, dialog_view: Any, year: int, month: int, day: int
                ) -> None:
                    plugin._on_calendar_date(year, month, day, target)

            self._calendar_listener = DateSetListener()
            dialog = DatePickerDialog(
                activity,
                self._calendar_listener,
                *self._calendar_initial_date(target),
            )
            dialog.show()
        except Exception as exc:
            self._set_status(f"Календарь недоступен: {exc}", error=True)

    def _on_calendar_date(
        self, year: int, month: int, day: int, target: str = "date"
    ) -> None:
        value = f"{year:04d}-{month + 1:02d}-{day:02d}"
        if target == "quick_date_from":
            self.cfg.quick_date_from = value
        else:
            self.cfg.date = value
        self._save_cfg()
        self._set_status(f"Дата: {value}")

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
        self.cfg.target_user = (
            self._menu_value("menu_target", self.cfg.target_user or "") or None
        )
        self.cfg.quick_min_minutes = parse_positive_int(
            self._menu_value(
                "menu_quick_min_minutes", str(self.cfg.quick_min_minutes)
            )
        )
        self.cfg.quick_max_minutes = parse_positive_int(
            self._menu_value(
                "menu_quick_max_minutes", str(self.cfg.quick_max_minutes)
            )
        )
        if self.cfg.quick_min_minutes > self.cfg.quick_max_minutes:
            raise ValueError(
                "Минимум больше максимума"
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
        if self.cfg.date:
            try:
                day_timestamps(self.cfg.date)
            except ValueError as exc:
                self._set_status(str(exc), error=True)
                return
        if self.cfg.quick_date_from:
            try:
                quick_range_timestamps(self.cfg.quick_date_from)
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
        self._start_search(quick=False)

    def _on_quick_find_click(self, view: Any) -> None:
        try:
            self._apply_menu_settings()
        except Exception as exc:
            self._set_status(
                f"Не удалось применить настройки: {exc}", error=True
            )
            return
        self._start_search(quick=True)

    def _menu_source(self, context: Any) -> str | None:
        if not hasattr(context, "get"):
            return None
        dialog_id = context.get("dialog_id")
        if dialog_id:
            return str(int(dialog_id))
        chat_id = context.get("chatId")
        if chat_id is None:
            return None
        chat_id = int(chat_id)
        chat = context.get("chat")
        class_name = type(chat).__name__.casefold() if chat is not None else ""
        if "channel" in class_name:
            return str(-1000000000000 - chat_id)
        if "chat" in class_name:
            return str(-chat_id)
        return str(chat_id)

    def _on_menu_quick_search(self, context: Any) -> None:
        try:
            self.cfg = self._load_cfg()
            account = context.get("account") if hasattr(context, "get") else None
            source = self._menu_source(context)
        except Exception as exc:
            self._set_status(
                f"Не удалось запустить быстрый поиск: {exc}",
                error=True,
            )
            return
        if source is None:
            self._set_status(
                "Не удалось определить открытый чат", error=True
            )
            return
        self._start_search(account=account, quick=True, source=source)

    def _start_search(
        self,
        account: int | None = None,
        quick: bool = False,
        source: str | None = None,
    ) -> None:
        if not _zwylib_async_available():
            self._set_status(
                f"Для поиска нужна ZwyLib {MIN_ZWYLIB_VERSION}+",
                error=True,
            )
            return
        if getattr(self, "_search_running", False):
            self._set_status("Поиск уже выполняется")
            return
        if account is not None:
            try:
                account = int(account)
            except (TypeError, ValueError):
                self._set_status(
                    "Не удалось определить аккаунт", error=True
                )
                return
        if account is None:
            try:
                account = self._selected_account()
            except Exception as exc:
                self._set_status(
                    f"Не удалось определить аккаунт: {exc}", error=True
                )
                return
        self._search_running = True
        self._set_status(
            "Быстрый поиск..." if quick else "Запуск поиска..."
        )
        try:
            self._submit_task(
                self._run_settings_find(account, quick=quick, source=source)
            )
        except Exception as exc:
            self._search_running = False
            self._set_status(
                f"Не удалось запустить поиск: {exc}", error=True
            )

    async def _run_settings_find(
        self,
        account: int,
        quick: bool = False,
        source: str | None = None,
    ) -> None:
        try:
            await self._find_videos(account, quick=quick, source=source)
        except Exception as exc:
            self._set_status(f"Ошибка поиска: {format_error(exc)}", error=True)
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

    async def _command_set_target(
        self, params: Any, account: int, target: str = ""
    ) -> None:
        target = target.strip()
        self.cfg.target_user = target or None
        self._save_cfg()
        self._notify(f"Цель: {target or 'Saved Messages'}")

    async def _command_find_videos(self, params: Any, account: int) -> None:
        await self._find_videos(account, quick=False)

    async def _find_videos(
        self, account: int, quick: bool, source: str | None = None
    ) -> None:
        channels = [source] if source is not None else self.cfg.channels
        if not channels:
            self._notify(
                "Добавьте канал в настройках плагина",
                error=True,
            )
            self._set_status("Добавьте канал в настройках", error=True)
            return
        if quick:
            if self.cfg.quick_min_minutes > self.cfg.quick_max_minutes:
                self._set_status(
                    "Минимум больше максимума",
                    error=True,
                )
                return
            try:
                date_from, date_to = quick_range_timestamps(
                    self.cfg.quick_date_from
                )
            except ValueError as exc:
                self._set_status(str(exc), error=True)
                return
        else:
            if not self.cfg.date:
                self._notify("Выберите дату в календаре", error=True)
                self._set_status("Выберите дату в календаре", error=True)
                return
            try:
                date_from, date_to = day_timestamps(self.cfg.date)
            except ValueError as exc:
                self._notify(str(exc), error=True)
                self._set_status(str(exc), error=True)
                return

        self._notify("Идёт поиск видео...")
        if quick:
            start_label = self.cfg.quick_date_from or "последнего месяца"
            self._set_status(
                f"Быстрый поиск: с {start_label}, "
                f"{self.cfg.quick_min_minutes}–{self.cfg.quick_max_minutes} мин"
            )
        else:
            self._set_status(f"Поиск: 0/{len(channels)}")
        found: list[tuple[Any, list[Any]]] = []
        errors: list[str] = []
        for index, channel in enumerate(channels, start=1):
            self._set_status(f"Поиск: {index}/{len(channels)} — {channel}")
            try:
                source_peer, messages = await fetch_channel_history(
                    account, channel, date_from, date_to
                )
                if quick:
                    videos = filter_videos_by_duration(
                        messages,
                        self.cfg.quick_min_minutes * 60,
                        self.cfg.quick_max_minutes * 60,
                    )
                else:
                    videos = [
                        message
                        for message in messages
                        if is_video_message(message)
                    ]
                if videos:
                    found.append((source_peer, videos))
            except Exception as exc:
                self.logger.warning(
                    "Channel %s failed: %s", channel, format_error(exc)
                )
                errors.append(f"{channel}: {format_error(exc)}")

        if not found:
            if errors:
                self._notify(
                    "Не удалось прочитать каналы: " + "; ".join(errors),
                    error=True,
                )
                self._set_status(
                    "Не удалось прочитать каналы: " + "; ".join(errors),
                    error=True,
                )
            else:
                self._notify("Ничего не найдено.")
                self._set_status("Ничего не найдено")
            return

        target = self.cfg.target_user or "saved"
        self._set_status("Поиск завершён, подготовка пересылки...")
        try:
            target_peer = await resolve_peer(account, target)
        except Exception as exc:
            self._notify(f"Цель не найдена: {format_error(exc)}", error=True)
            self._set_status(
                f"Цель не найдена: {format_error(exc)}", error=True
            )
            return

        forwarded = 0
        for source_peer, videos in found:
            self._set_status(f"Отправка видео: {forwarded}")
            try:
                forwarded += await forward_messages(
                    account, source_peer, target_peer, videos
                )
            except Exception as exc:
                self.logger.warning(
                    "Forward failed: %s", format_error(exc)
                )
                errors.append(format_error(exc))
        if forwarded:
            self._notify(f"Отправлено: {forwarded} видео")
        if errors:
            self._notify(
                "Часть видео не отправлена: " + "; ".join(errors), error=True
            )
        self._set_status(
            f"Готово: отправлено {forwarded} видео", error=bool(errors)
        )
