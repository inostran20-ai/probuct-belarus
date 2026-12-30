import unittest
from unittest.mock import patch

import telegram
from telegram import (
    filter_messages_by_date,
    filter_videos_by_duration,
    forward_messages,
    format_error,
    is_video_message,
    iter_values,
    peer_from_menu_context,
    resolve_peer,
    TelegramRequestError,
    video_duration,
)


class JavaList:
    def __init__(self, values) -> None:
        self.values = values

    def size(self) -> int:
        return len(self.values)

    def get(self, index: int):
        return self.values[index]

    def add(self, value) -> None:
        self.values.append(value)


class DocumentAttributeVideo:
    def __init__(self, duration=None) -> None:
        self.duration = duration


class Message:
    def __init__(self, date: int, media=None) -> None:
        self.date = date
        self.media = media


class TelegramTests(unittest.TestCase):
    def test_iter_values_supports_java_lists(self) -> None:
        self.assertEqual(iter_values(JavaList([1, 2])), [1, 2])

    def test_detects_video_by_mime_type(self) -> None:
        document = type("Document", (), {"mime_type": "video/mp4", "attributes": []})()
        media = type("Media", (), {"document": document})()

        self.assertTrue(is_video_message(Message(1, media)))

    def test_detects_video_by_attribute(self) -> None:
        document = type(
            "Document",
            (),
            {"mime_type": "application/octet-stream", "attributes": [DocumentAttributeVideo()]},
        )()
        media = type("Media", (), {"document": document})()

        self.assertTrue(is_video_message(Message(1, media)))

    def test_duration_filter_uses_video_attributes(self) -> None:
        def video_with_duration(duration):
            document = type(
                "Document",
                (),
                {
                    "mime_type": "video/mp4",
                    "attributes": [DocumentAttributeVideo(duration)],
                },
            )()
            media = type("Media", (), {"document": document})()
            return Message(1, media)

        short = video_with_duration(30)
        minimum = video_with_duration(60)
        maximum = video_with_duration(480)
        long = video_with_duration(481)
        unknown = video_with_duration(None)

        self.assertEqual(video_duration(minimum), 60)
        self.assertEqual(
            filter_videos_by_duration(
                [short, minimum, maximum, long, unknown], 60, 480
            ),
            [minimum, maximum],
        )

    def test_ignores_non_video_messages(self) -> None:
        self.assertFalse(is_video_message(Message(1)))

    def test_filters_date_with_exclusive_end(self) -> None:
        messages = [Message(10), Message(20), Message(30)]

        self.assertEqual(filter_messages_by_date(messages, 10, 30), messages[:2])


class Integer:
    def __init__(self, value: int) -> None:
        self.value = value


class Long:
    def __init__(self, value: int) -> None:
        self.value = value


class ForwardRequest:
    def __init__(self) -> None:
        self.id = JavaList([])
        self.random_id = JavaList([])


class FakeTLRPC:
    TL_messages_forwardMessages = ForwardRequest


class FakeRequests:
    def __init__(self) -> None:
        self.requests = []

    async def async_send(self, request, **kwargs):
        self.requests.append(request)


class ForwardTests(unittest.IsolatedAsyncioTestCase):
    async def test_forward_uses_int_ids_and_long_random_ids(self) -> None:
        requests = FakeRequests()
        message = Message(1)
        message.id = 42
        with patch.multiple(
            telegram,
            Integer=Integer,
            Long=Long,
            TLRPC=FakeTLRPC,
            Requests=requests,
        ):
            forwarded = await forward_messages(0, "source", "target", [message])

        self.assertEqual(forwarded, 1)
        request = requests.requests[0]
        self.assertIsInstance(request.id.get(0), Integer)
        self.assertEqual(request.id.get(0).value, 42)
        self.assertIsInstance(request.random_id.get(0), Long)


class TL_channel:
    id = 123
    access_hash = 456


class TL_chat:
    id = 3277960234


class FakeResolveTLRPC:
    TL_contacts_resolveUsername = lambda username: ("resolve", username)
    TL_inputPeerChannel = lambda **kwargs: kwargs
    TL_inputPeerChat = lambda **kwargs: kwargs


class ResolveRequests:
    def __init__(self) -> None:
        self.response = type(
            "Response",
            (),
            {"chats": JavaList([TL_channel()]), "users": JavaList([])},
        )()

    async def async_send(self, request, **kwargs):
        return self.response


class ResolveTests(unittest.IsolatedAsyncioTestCase):
    async def test_resolve_username_reads_chats_list(self) -> None:
        requests = ResolveRequests()
        with patch.multiple(
            telegram,
            Integer=Integer,
            Long=Long,
            TLRPC=FakeResolveTLRPC,
            Requests=requests,
        ):
            peer = await resolve_peer(0, "@channel", preferred="channel")

        self.assertEqual(peer["channel_id"].value, 123)
        self.assertEqual(peer["access_hash"].value, 456)

    async def test_resolve_uses_messages_controller_peer(self) -> None:
        requests = ResolveRequests()

        class Controller:
            @staticmethod
            def getInputPeer(resolved):
                return "controller-peer"

        with patch.multiple(
            telegram,
            Integer=Integer,
            Long=Long,
            TLRPC=FakeResolveTLRPC,
            Requests=requests,
            MessagesController=Controller,
        ):
            peer = await resolve_peer(0, "@channel", preferred="channel")

        self.assertEqual(peer, "controller-peer")

    async def test_numeric_dialog_id_uses_java_long(self) -> None:
        requests = ResolveRequests()

        class Controller:
            def __init__(self) -> None:
                self.value = None

            def getInputPeer(self, value):
                self.value = value
                return "peer"

        controller = Controller()
        with patch.multiple(
            telegram,
            Integer=Integer,
            Long=Long,
            TLRPC=FakeResolveTLRPC,
            Requests=requests,
            get_messages_controller=lambda account: controller,
        ):
            peer = await resolve_peer(0, "-1000000000123")

        self.assertEqual(peer, "peer")
        self.assertIsInstance(controller.value, Long)
        self.assertEqual(controller.value.value, -1000000000123)

    async def test_basic_group_id_builds_input_peer_directly(self) -> None:
        requests = ResolveRequests()
        with patch.multiple(
            telegram,
            Integer=Integer,
            Long=Long,
            TLRPC=FakeResolveTLRPC,
            Requests=requests,
        ):
            peer = await resolve_peer(0, "-3277960234")

        self.assertEqual(peer["chat_id"].value, 3277960234)


class MenuContextTests(unittest.TestCase):
    def test_chat_object_is_used_directly(self) -> None:
        chat = TL_chat()

        class Controller:
            @staticmethod
            def getInputPeer(resolved):
                raise AssertionError("controller should not be called")

        with patch.multiple(
            telegram,
            MessagesController=Controller,
            TLRPC=FakeResolveTLRPC,
            Long=Long,
        ):
            peer = peer_from_menu_context({"chat": chat}, 0)

        self.assertEqual(peer["chat_id"].value, 3277960234)


class ErrorFormattingTests(unittest.TestCase):
    def test_private_channel_error_is_readable(self) -> None:
        error = TelegramRequestError(400, "CHANNEL_PRIVATE")

        self.assertIn("откройте", format_error(error))

    def test_java_error_uses_readable_message(self) -> None:
        class JavaError:
            code = 400

            def getMessage(self):
                return "PEER_ID_INVALID"

        self.assertIn("ID чата", format_error(JavaError()))

    def test_timeout_error_is_readable(self) -> None:
        self.assertIn("не ответил", format_error(TimeoutError()))

    def test_type_error_is_readable(self) -> None:
        self.assertIn("peer чата", format_error(TypeError("bad argument")))


if __name__ == "__main__":
    unittest.main()
