from base_plugin import BasePlugin, MenuItemData, MenuItemType
from client_utils import get_messages_controller, send_message
from typing import Any, List
from ui.settings import Input

__id__ = "video_forwarder"
__name__ = "Video Forwarder"
__description__ = (
    "Пересылает видео длительностью от 1 до 9 минут указанному пользователю"
)
__author__ = "You"
__version__ = "1.0.0"
__icon__ = "exteraPlugins/1"
__app_version__ = ">=12.5.1"
__sdk_version__ = ">=1.4.4.3"

DEFAULT_TARGET_USER_ID = "8471834313"
DEFAULT_MIN_DURATION = "60"
DEFAULT_MAX_DURATION = "540"
MESSAGES_TO_CHECK = 10


class VideoForwarderPlugin(BasePlugin):
    def __init__(self):
        super().__init__()
        self.menu_item_id = None

    def on_plugin_load(self):
        self.menu_item_id = self.add_menu_item(
            MenuItemData(
                menu_type=MenuItemType.CHAT_ACTION_MENU,
                text="Переслать видео",
                on_click=self._on_menu_click,
            )
        )
        self.logger.info("Video Forwarder plugin loaded")

    def on_plugin_unload(self):
        if self.menu_item_id is not None:
            self.remove_menu_item(self.menu_item_id)
            self.menu_item_id = None

    def create_settings(self) -> List[Any]:
        return [
            Input(
                key="target_user_id",
                text="ID получателя",
                default=DEFAULT_TARGET_USER_ID,
                subtext="Кому пересылать видео",
                icon="msg_settings",
            ),
            Input(
                key="min_duration",
                text="Мин. длительность (сек)",
                default=DEFAULT_MIN_DURATION,
                subtext="Минимальная длина видео в секундах",
                icon="msg_settings",
            ),
            Input(
                key="max_duration",
                text="Макс. длительность (сек)",
                default=DEFAULT_MAX_DURATION,
                subtext="Максимальная длина видео в секундах",
                icon="msg_settings",
            ),
        ]

    def _on_menu_click(self, context: dict):
        chat_id = context.get("chatId") or context.get("dialog_id")
        if not chat_id:
            self.logger.warning("Не удалось определить ID канала")
            return

        try:
            target_user_id = str(
                self.get_setting("target_user_id", DEFAULT_TARGET_USER_ID)
            ).strip()
            min_duration = int(
                self.get_setting("min_duration", DEFAULT_MIN_DURATION)
            )
            max_duration = int(
                self.get_setting("max_duration", DEFAULT_MAX_DURATION)
            )
            if min_duration < 0 or max_duration < min_duration:
                raise ValueError("Некорректный диапазон длительности")
            target_peer = int(target_user_id)

            controller = get_messages_controller()
            messages = controller.getMessages(chat_id, MESSAGES_TO_CHECK)
            for message in messages:
                if not self._is_video_in_range(
                    message, min_duration, max_duration
                ):
                    continue
                send_message(
                    {
                        "peer": target_peer,
                        "message": "",
                        "replyToMsg": message,
                    }
                )
                duration = int(message.media.document.duration or 0)
                self.logger.info(
                    f"Видео длительностью {duration} сек переслано "
                    f"пользователю {target_user_id}"
                )
                return

            self.logger.info("Подходящих видео не найдено")
        except Exception as exc:
            self.logger.error(f"Ошибка при пересылке видео: {exc}")

    @staticmethod
    def _is_video_in_range(
        message: Any, min_duration: int, max_duration: int
    ) -> bool:
        media = getattr(message, "media", None)
        document = getattr(media, "document", None)
        if document is None:
            return False
        mime_type = getattr(document, "mime_type", "") or ""
        if not str(mime_type).startswith("video/"):
            return False
        try:
            duration = int(getattr(document, "duration", 0) or 0)
        except (TypeError, ValueError):
            return False
        return min_duration <= duration <= max_duration
