from __future__ import annotations

import asyncio
import threading
from datetime import datetime, timezone
from typing import Any

from base_plugin import BasePlugin
from ui.settings import Header, Input, Text

try:
    from ui.bulletin import BulletinHelper
except Exception:
    BulletinHelper = None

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
    fetch_history,
    filter_videos_by_duration,
    format_error,
    forward_messages,
    is_video_message,
    menu_source_label,
    peer_from_menu_context,
    resolve_peer,
)

PLUGIN_ID = "video_interest_finder"
PLUGIN_NAME = "Video Interest Finder"


class VideoInterestFinderPlugin(BasePlugin):
    def on_plugin_load(self) -> None:
        self.cfg = self._load_cfg()
        self._calendar_listener = None
        self._menu_item_id = None
        self._search_running = False
        self._search_thread = None
        self._search_loop = None
        self._search_task = None
        self._closed = False
        self._register_menu_item()

    def on_plugin_unload(self) -> None:
        self._closed = True
        self._cancel_search()
        if getattr(self, "_menu_item_id", None):
            try:
                self.remove_menu_item(self._menu_item_id)
            except Exception as exc:
                self.logger.warning("Cannot remove menu item: %s", exc)
            self._menu_item_id = None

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
            self.logger.warning("Cannot register menu item: %s", exc)

    def _load_cfg(self) -> PluginConfig:
        try:
            return loads_config(self.get_setting("cfg", "{}"))
        except (TypeError, ValueError) as exc:
            self.logger.warning("Cannot parse config: %s", exc)
            return PluginConfig()
        except Exception as exc:
            self.logger.warning("Cannot read config: %s", exc)
            return PluginConfig()

    def _save_cfg(self, sync_menu: bool = True) -> None:
        self.set_setting("cfg", dump_config(self.cfg), reload_settings=False)
        if not sync_menu:
            return
        values = {
            "menu_channels": ", ".join(self.cfg.channels),
            "menu_target": self.cfg.target_user or "",
            "menu_quick_min_minutes": str(self.cfg.quick_min_minutes),
            "menu_quick_max_minutes": str(self.cfg.quick_max_minutes),
        }
        for key, value in values.items():
            self.set_setting(key, value, reload_settings=False)

    def _notify(self, text: str, error: bool = False) -> None:
        if BulletinHelper is not None:
            try:
                if error:
                    BulletinHelper.show_error(text)
                else:
                    BulletinHelper.show_info(text)
                return
            except Exception as exc:
                self.logger.warning("Cannot show bulletin: %s", exc)
        try:
            from android_utils import run_on_ui_thread
            from android.widget import Toast
            from client_utils import get_last_fragment

            fragment = get_last_fragment()
            context = fragment.getParentActivity() if fragment else None
            if context is None:
                raise RuntimeError("Activity is unavailable")
            run_on_ui_thread(
                lambda: Toast.makeText(
                    context, text, Toast.LENGTH_LONG
                ).show()
            )
            return
        except Exception as exc:
            self.logger.warning("Cannot show toast: %s", exc)
        if error:
            self.logger.error(text)
        else:
            self.logger.info(text)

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
            Header(text="Обычный поиск"),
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
                text="Сохранить настройки",
                subtext="Применить значения полей выше",
                on_click=self._on_save_click,
            ),
            Text(
                text="Найти видео",
                subtext="Все видео за выбранный день",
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
            self._set_status(
                f"Календарь недоступен: {format_error(exc)}", error=True
            )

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
                self.logger.warning("Cannot update status: %s", fallback_exc)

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
            raise ValueError("Минимум больше максимума")
        self._save_cfg(sync_menu=False)

    def _selected_account(self) -> int:
        try:
            from client_utils import get_selected_account

            account = get_selected_account()
            if account is not None:
                return int(account)
        except Exception as exc:
            self.logger.warning("Cannot get selected account: %s", exc)
        from org.telegram.messenger import UserConfig

        return int(UserConfig.selectedAccount)

    def _on_save_click(self, view: Any) -> None:
        try:
            self._apply_menu_settings()
            if self.cfg.date:
                day_timestamps(self.cfg.date)
            if self.cfg.quick_date_from:
                quick_range_timestamps(self.cfg.quick_date_from)
        except Exception as exc:
            self._set_status(
                f"Не удалось сохранить: {format_error(exc)}", error=True
            )
            return
        self._set_status("Настройки сохранены")
        self._notify("Настройки сохранены")

    def _cancel_search(self) -> None:
        loop = self._search_loop
        task = self._search_task
        if loop is not None and task is not None:
            try:
                loop.call_soon_threadsafe(task.cancel)
            except RuntimeError:
                pass

    def _start_search(
        self,
        account: int | None = None,
        quick: bool = False,
        source_peer: Any = None,
        source_label: str | None = None,
    ) -> None:
        if self._search_running:
            message = "Поиск уже выполняется"
            self._set_status(message)
            self._notify(message)
            return
        if account is None:
            try:
                account = self._selected_account()
            except Exception as exc:
                message = (
                    f"Не удалось определить аккаунт: {format_error(exc)}"
                )
                self._set_status(message, error=True)
                self._notify(message, error=True)
                return
        self._search_running = True
        self._set_status(
            "Быстрый поиск..." if quick else "Запуск поиска..."
        )
        if quick:
            self._notify("Быстрый поиск запущен...")
        else:
            self._notify("Поиск запущен...")
        coro = self._run_search(account, quick, source_peer, source_label)

        def runner() -> None:
            async def wrapped() -> None:
                self._search_loop = asyncio.get_running_loop()
                self._search_task = asyncio.current_task()
                await coro

            try:
                asyncio.run(wrapped())
            except asyncio.CancelledError:
                pass
            except Exception as exc:
                message = f"Ошибка поиска: {format_error(exc)}"
                self._set_status(message, error=True)
                self._notify(message, error=True)
            finally:
                self._search_running = False
                self._search_loop = None
                self._search_task = None

        thread = threading.Thread(target=runner, daemon=True)
        self._search_thread = thread
        try:
            thread.start()
        except Exception as exc:
            coro.close()
            self._search_running = False
            message = f"Не удалось запустить поиск: {format_error(exc)}"
            self._set_status(message, error=True)
            self._notify(message, error=True)

    async def _run_search(
        self,
        account: int,
        quick: bool,
        source_peer: Any,
        source_label: str | None,
    ) -> None:
        if self._closed:
            return
        await self._find_videos(account, quick, source_peer, source_label)

    def _on_find_click(self, view: Any) -> None:
        try:
            self._apply_menu_settings()
        except Exception as exc:
            message = (
                f"Не удалось применить настройки: {format_error(exc)}"
            )
            self._set_status(message, error=True)
            self._notify(message, error=True)
            return
        self._start_search(quick=False)

    def _on_quick_find_click(self, view: Any) -> None:
        try:
            self._apply_menu_settings()
        except Exception as exc:
            message = (
                f"Не удалось применить настройки: {format_error(exc)}"
            )
            self._set_status(message, error=True)
            self._notify(message, error=True)
            return
        self._start_search(quick=True)

    def _on_menu_quick_search(self, context: Any) -> None:
        try:
            self.cfg = self._load_cfg()
            account = context.get("account") if hasattr(context, "get") else None
            if account is None:
                account = self._selected_account()
            account = int(account)
            source_peer = peer_from_menu_context(context, account)
            source_label = menu_source_label(context)
        except Exception as exc:
            message = f"Не удалось запустить поиск: {format_error(exc)}"
            self._set_status(message, error=True)
            self._notify(message, error=True)
            return
        self._start_search(
            account=account,
            quick=True,
            source_peer=source_peer,
            source_label=source_label,
        )

    async def _command_find_videos(self, params: Any, account: int) -> None:
        await self._find_videos(account, quick=False)

    async def _find_videos(
        self,
        account: int,
        quick: bool,
        source_peer: Any = None,
        source_label: str | None = None,
    ) -> None:
        if source_peer is not None:
            sources = [(source_label or "открытый чат", source_peer)]
        else:
            sources = [(channel, None) for channel in self.cfg.channels]
        if not sources:
            message = "Добавьте канал в настройках"
            self._set_status(message, error=True)
            self._notify(message, error=True)
            return
        if quick:
            if self.cfg.quick_min_minutes > self.cfg.quick_max_minutes:
                message = "Минимум больше максимума"
                self._set_status(message, error=True)
                self._notify(message, error=True)
                return
            try:
                date_from, date_to = quick_range_timestamps(
                    self.cfg.quick_date_from
                )
            except ValueError as exc:
                message = format_error(exc)
                self._set_status(message, error=True)
                self._notify(message, error=True)
                return
        else:
            if not self.cfg.date:
                message = "Выберите дату в календаре"
                self._set_status(message, error=True)
                self._notify(message, error=True)
                return
            try:
                date_from, date_to = day_timestamps(self.cfg.date)
            except ValueError as exc:
                message = format_error(exc)
                self._set_status(message, error=True)
                self._notify(message, error=True)
                return

        self._notify("Идёт поиск видео...")
        found: list[tuple[Any, list[Any]]] = []
        errors: list[str] = []
        for index, (label, peer) in enumerate(sources, start=1):
            self._set_status(f"Поиск: {index}/{len(sources)} — {label}")
            try:
                if peer is None:
                    peer = await resolve_peer(account, label, preferred="channel")
                messages = await fetch_history(account, peer, date_from, date_to)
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
                    found.append((peer, videos))
            except Exception as exc:
                self.logger.warning("Channel %s failed: %s", label, format_error(exc))
                errors.append(f"{label}: {format_error(exc)}")

        if not found:
            if errors:
                message = (
                    "Не удалось прочитать каналы: " + "; ".join(errors)
                )
                self._notify(message, error=True)
                self._set_status(message, error=True)
            else:
                self._notify("Ничего не найдено.")
                self._set_status("Ничего не найдено")
            return

        target = self.cfg.target_user or "saved"
        self._set_status("Подготовка пересылки...")
        try:
            target_peer = await resolve_peer(account, target)
        except Exception as exc:
            message = f"Цель не найдена: {format_error(exc)}"
            self._notify(message, error=True)
            self._set_status(message, error=True)
            return

        forwarded = 0
        for peer, videos in found:
            self._set_status(f"Отправка видео: {forwarded}")
            try:
                forwarded += await forward_messages(account, peer, target_peer, videos)
            except Exception as exc:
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
