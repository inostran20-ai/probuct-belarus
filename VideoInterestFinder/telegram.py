from __future__ import annotations

import asyncio
import inspect
import random
import re
from typing import Any

try:
    from java.lang import Integer, Long
    from org.telegram.tgnet import TLRPC
except Exception as exc:
    Integer = None
    Long = None
    TLRPC = None
    TL_IMPORT_ERROR = exc
else:
    TL_IMPORT_ERROR = None

try:
    from client_utils import get_messages_controller
except Exception:
    get_messages_controller = None

try:
    from client_utils import send_request
except Exception:
    send_request = None

try:
    from client_utils import account_scope
except Exception:
    account_scope = None

try:
    from org.telegram.messenger import MessagesController
except Exception:
    MessagesController = None

try:
    from zwylib import Requests
except Exception:
    Requests = None

_USERNAME_RE = re.compile(
    r"(?:https?://)?(?:t\.me|telegram\.me)/([A-Za-z0-9_]+)",
    re.IGNORECASE,
)
_SAVED_TARGETS = {"saved", "saved messages", "избранное"}


def _require_api() -> None:
    if Integer is None or Long is None or TLRPC is None:
        raise RuntimeError(f"Telegram API is unavailable: {TL_IMPORT_ERROR}")
    if send_request is None and Requests is None:
        raise RuntimeError("Telegram request API is unavailable")


class TelegramRequestError(Exception):
    def __init__(self, code: int, text: str) -> None:
        super().__init__(f"Telegram error {code}: {text}")
        self.code = code
        self.text = text


def _error_text(error: Any) -> str:
    if isinstance(error, TelegramRequestError):
        return error.text
    for name in ("text", "message", "localizedMessage"):
        try:
            value = getattr(error, name, None)
        except Exception:
            continue
        if value is not None:
            if isinstance(value, bytes):
                return value.decode("utf-8", errors="replace")
            return str(value)
    for name in ("getMessage", "getLocalizedMessage"):
        try:
            value = getattr(error, name)()
        except Exception:
            continue
        if value is not None:
            return str(value)
    return ""


def format_error(error: Any) -> str:
    if isinstance(error, (asyncio.TimeoutError, TimeoutError)):
        return "Telegram не ответил вовремя, попробуйте ещё раз"
    if isinstance(error, TypeError):
        return "Нет peer чата: откройте чат заново"
    if isinstance(error, (ValueError, RuntimeError)) and not isinstance(
        error, TelegramRequestError
    ):
        return str(error)
    code = getattr(error, "code", None)
    text = _error_text(error)
    normalized = text.upper()
    if any(
        marker in normalized
        for marker in ("CHANNEL_PRIVATE", "CHAT_PRIVATE", "USER_NOT_PARTICIPANT")
    ):
        return "Канал закрыт: откройте его и вступите"
    if "PEER_ID_INVALID" in normalized or "INPUT_PEER" in normalized:
        return "Telegram не принял ID чата: откройте чат заново"
    if "ACCESS_HASH" in normalized:
        return "Нет access hash чата: откройте чат в Telegram заново"
    if "AUTH_KEY_UNREGISTERED" in normalized:
        return "Нужно заново авторизоваться в exteraGram"
    if "FLOOD_WAIT" in normalized:
        match = re.search(r"FLOOD_WAIT_(\d+)", normalized)
        seconds = match.group(1) if match else "несколько"
        return f"Слишком много запросов: подождите {seconds} сек."
    if "TL_INPUTPEER" in normalized or "CONSTRUCTOR" in normalized:
        return "Нет доступа к чату: откройте его заново"
    if code is not None:
        return f"Ошибка Telegram API: {code}"
    if text and all(character.isprintable() for character in text):
        return text
    return type(error).__name__


async def _sdk_send(request: Any, account: int, timeout: float) -> Any:
    loop = asyncio.get_running_loop()
    future = loop.create_future()

    def resolve(response: Any, error: Any) -> None:
        if future.done():
            return
        if error:
            future.set_exception(
                TelegramRequestError(
                    int(getattr(error, "code", 0) or 0),
                    _error_text(error) or str(error),
                )
            )
        else:
            future.set_result(response)

    def callback(response: Any, error: Any) -> None:
        try:
            loop.call_soon_threadsafe(resolve, response, error)
        except RuntimeError:
            pass

    try:
        request_id = send_request(request, callback, account=account)
    except TypeError:
        if account_scope is not None:
            with account_scope(account):
                request_id = send_request(request, callback)
        else:
            request_id = send_request(request, callback)
    if not request_id:
        raise RuntimeError("Telegram request was cancelled")
    return await asyncio.wait_for(future, timeout)


async def _zwylib_send(request: Any, account: int, timeout: float) -> Any:
    try:
        parameters = inspect.signature(Requests.async_send).parameters
    except (TypeError, ValueError):
        parameters = {}
    kwargs = {}
    if "account" in parameters:
        kwargs["account"] = account
    if "request_timeout" in parameters:
        kwargs["request_timeout"] = timeout
    if "flood_wait_retries" in parameters:
        kwargs["flood_wait_retries"] = 2
    if account_scope is not None and "account" not in kwargs:
        with account_scope(account):
            return await Requests.async_send(request, **kwargs)
    return await Requests.async_send(request, **kwargs)


async def _async_send(request: Any, account: int, timeout: float = 30) -> Any:
    _require_api()
    if send_request is not None:
        return await _sdk_send(request, account, timeout)
    return await _zwylib_send(request, account, timeout)


def iter_values(values: Any) -> list[Any]:
    if values is None:
        return []
    size = getattr(values, "size", None)
    get = getattr(values, "get", None)
    if callable(size) and callable(get):
        return [get(index) for index in range(size())]
    return list(values)


def message_text(message: Any) -> str:
    return str(getattr(message, "message", "") or "")


def message_date(message: Any) -> int:
    return int(getattr(message, "date", 0) or 0)


def message_id(message: Any) -> int:
    return int(getattr(message, "id", 0) or 0)


def is_video_message(message: Any) -> bool:
    media = getattr(message, "media", None)
    if media is None:
        return False
    if getattr(media, "video", None) is not None:
        return True
    document = getattr(media, "document", None)
    if document is None:
        return False
    mime_type = str(getattr(document, "mime_type", "") or "").casefold()
    if mime_type.startswith("video/"):
        return True
    return any(
        "documentattributevideo" in type(attribute).__name__.casefold()
        for attribute in iter_values(getattr(document, "attributes", None))
    )


def video_duration(message: Any) -> int | None:
    media = getattr(message, "media", None)
    document = getattr(media, "document", None)
    for attribute in iter_values(getattr(document, "attributes", None)):
        duration = getattr(attribute, "duration", None)
        if duration is not None:
            try:
                return int(duration)
            except (TypeError, ValueError):
                pass
    for owner in (media, message):
        duration = getattr(owner, "duration", None)
        if duration is not None:
            try:
                return int(duration)
            except (TypeError, ValueError):
                pass
    return None


def filter_videos_by_duration(
    messages: list[Any], min_seconds: int, max_seconds: int
) -> list[Any]:
    if min_seconds > max_seconds:
        raise ValueError("Минимум больше максимума")
    filtered = []
    for message in messages:
        if not is_video_message(message):
            continue
        duration = video_duration(message)
        if duration is not None and min_seconds <= duration <= max_seconds:
            filtered.append(message)
    return filtered


def filter_messages_by_date(
    messages: list[Any], date_from: int, date_to: int
) -> list[Any]:
    return [
        message
        for message in messages
        if date_from <= message_date(message) < date_to
    ]


def _username(value: str) -> str | None:
    value = value.strip()
    if value.startswith("@") and len(value) > 1:
        return value[1:]
    match = _USERNAME_RE.search(value)
    return match.group(1) if match else None


def _input_peer_from_resolved(
    resolved: Any, preferred: str | None, prefer_controller: bool = True
) -> Any:
    resolved_id = getattr(resolved, "id", None)
    if resolved_id is None:
        raise ValueError("Telegram not returned a user or channel ID")
    class_name = type(resolved).__name__.casefold()
    is_user = "user" in class_name
    is_channel = "channel" in class_name or (
        preferred == "channel" and not is_user and "chat" not in class_name
    )
    is_chat = "chat" in class_name and not is_channel
    access_hash = getattr(resolved, "access_hash", None)
    if is_channel and not access_hash:
        raise ValueError("Канал закрыт: откройте его и вступите")
    if not is_channel and not is_chat and not access_hash:
        raise ValueError("User access hash is missing")
    if prefer_controller and MessagesController is not None:
        try:
            return MessagesController.getInputPeer(resolved)
        except Exception:
            pass
    if is_channel:
        return TLRPC.TL_inputPeerChannel(
            channel_id=Long(int(resolved_id)),
            access_hash=Long(int(access_hash)),
        )
    if is_chat:
        return TLRPC.TL_inputPeerChat(chat_id=Long(int(resolved_id)))
    return TLRPC.TL_inputPeerUser(
        user_id=Long(int(resolved_id)), access_hash=Long(int(access_hash))
    )


def _input_peer_by_dialog_id(account: int, dialog_id: Any) -> Any:
    value = int(dialog_id)
    if value < 0 and value > -1000000000000:
        return TLRPC.TL_inputPeerChat(chat_id=Long(-value))
    if get_messages_controller is None:
        raise RuntimeError("Messages controller is unavailable")
    controller = get_messages_controller(account)
    if Long is not None:
        try:
            return controller.getInputPeer(Long(value))
        except TypeError:
            pass
    return controller.getInputPeer(value)


async def resolve_peer(
    account: int, value: str, preferred: str | None = None
) -> Any:
    _require_api()
    value = value.strip()
    if not value:
        raise ValueError("Empty chat ID or username")
    if preferred is None and value.casefold() in _SAVED_TARGETS:
        return TLRPC.TL_inputPeerSelf()
    username = _username(value)
    if username:
        response = await _async_send(
            TLRPC.TL_contacts_resolveUsername(username=username), account
        )
        chats = iter_values(getattr(response, "chats", None))
        users = iter_values(getattr(response, "users", None))
        resolved = chats[0] if chats else users[0] if users else None
        if resolved is None:
            raise ValueError(f"Telegram not found username: {username}")
        return _input_peer_from_resolved(resolved, preferred)
    try:
        peer_id = int(value)
    except ValueError as exc:
        raise ValueError("Use @username, a t.me link or a numeric ID") from exc
    peer = _input_peer_by_dialog_id(account, peer_id)
    if peer is None:
        raise ValueError(f"Unknown dialog ID: {peer_id}; open the dialog first")
    return peer


def peer_from_menu_context(context: Any, account: int) -> Any:
    if not hasattr(context, "get"):
        raise ValueError("Не удалось определить открытый чат")
    chat = context.get("chat")
    user = context.get("user")
    direct_error = None
    for resolved in (chat, user):
        if resolved is None:
            continue
        try:
            return _input_peer_from_resolved(
                resolved, preferred=None, prefer_controller=False
            )
        except (TypeError, ValueError) as exc:
            direct_error = exc
        if MessagesController is not None:
            try:
                return MessagesController.getInputPeer(resolved)
            except Exception:
                pass
    dialog_id = context.get("dialog_id")
    if dialog_id is not None and get_messages_controller is not None:
        peer = _input_peer_by_dialog_id(account, dialog_id)
        if peer is not None:
            return peer
    chat_id = context.get("chatId")
    if chat_id is not None and get_messages_controller is not None:
        chat_id = int(chat_id)
        class_name = type(chat).__name__.casefold() if chat is not None else ""
        if "channel" in class_name:
            dialog_id = -1000000000000 - chat_id
        elif "chat" in class_name:
            dialog_id = -chat_id
        else:
            dialog_id = chat_id
        peer = _input_peer_by_dialog_id(account, dialog_id)
        if peer is not None:
            return peer
    if direct_error is not None:
        raise direct_error
    raise ValueError("Не удалось определить открытый чат")


def menu_source_label(context: Any) -> str:
    if hasattr(context, "get"):
        dialog_id = context.get("dialog_id")
        if dialog_id:
            return str(int(dialog_id))
    return "открытый чат"


async def fetch_history(
    account: int,
    peer: Any,
    date_from: int,
    date_to: int,
    limit: int = 100,
    max_pages: int = 20,
) -> list[Any]:
    _require_api()
    collected: list[Any] = []
    seen: set[int] = set()
    offset_id = 0
    for _ in range(max_pages):
        request = TLRPC.TL_messages_getHistory(
            peer=peer,
            offset_id=offset_id,
            offset_date=0,
            add_offset=0,
            limit=limit,
            max_id=0,
            min_id=0,
            hash=0,
        )
        response = await _async_send(request, account)
        batch = iter_values(getattr(response, "messages", None))
        if not batch:
            break
        for message in batch:
            identifier = message_id(message)
            if identifier not in seen:
                seen.add(identifier)
                collected.append(message)
        if len(batch) < limit:
            break
        if min(message_date(message) for message in batch) < date_from:
            break
        ids = [message_id(message) for message in batch if message_id(message) > 0]
        if not ids:
            break
        next_offset = min(ids) - 1
        if next_offset <= 0 or next_offset == offset_id:
            break
        offset_id = next_offset
    return filter_messages_by_date(collected, date_from, date_to)


async def fetch_channel_history(
    account: int, channel: str, date_from: int, date_to: int
) -> tuple[Any, list[Any]]:
    peer = await resolve_peer(account, channel, preferred="channel")
    return peer, await fetch_history(account, peer, date_from, date_to)


def _random_long() -> int:
    value = random.getrandbits(64)
    if value >= 1 << 63:
        return value - (1 << 64)
    return value


async def forward_messages(
    account: int,
    source_peer: Any,
    target_peer: Any,
    messages: list[Any],
    chunk_size: int = 50,
) -> int:
    _require_api()
    forwarded = 0
    pending = [message for message in messages if message_id(message) > 0]
    for start in range(0, len(pending), chunk_size):
        chunk = pending[start : start + chunk_size]
        request = TLRPC.TL_messages_forwardMessages()
        request.from_peer = source_peer
        request.to_peer = target_peer
        for message in chunk:
            request.id.add(Integer(message_id(message)))
            request.random_id.add(Long(_random_long()))
        await _async_send(request, account)
        forwarded += len(chunk)
    return forwarded
