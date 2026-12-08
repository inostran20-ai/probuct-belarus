from typing import Any, List

from base_plugin import BasePlugin, HookResult, HookStrategy
from ui.settings import Header, Input, Text

__id__ = "probuct_belarus"
__name__ = "Probuct Belarus"
__description__ = "Starter plugin for exteraGram: rewrites .hello commands into a greeting"
__author__ = "inostran20-ai"
__version__ = "1.0.0"
__icon__ = "exteraPlugins/1"
__app_version__ = ">=12.5.1"
__sdk_version__ = ">=1.4.4.3"


DEFAULT_TEMPLATE = "Hello, {name}!"


class ProbuctBelarusPlugin(BasePlugin):
    def on_plugin_load(self):
        self.add_on_send_message_hook()
        self.logger.info("Probuct Belarus plugin loaded")

    def create_settings(self) -> List[Any]:
        return [
            Header(text="Probuct Belarus"),
            Input(
                key="template",
                text="Greeting template",
                default=DEFAULT_TEMPLATE,
                subtext="Use {name} where the entered name should appear.",
                icon="msg_edit",
            ),
            Text(
                text="Example",
                subtext=".hello Alice -> Hello, Alice!",
                icon="msg_info",
            ),
        ]

    def on_send_message_hook(self, account: int, params: Any) -> HookResult:
        if not isinstance(getattr(params, "message", None), str):
            return HookResult()

        raw_text = params.message.strip()
        if not raw_text.startswith(".hello"):
            return HookResult()

        parts = raw_text.split(" ", 1)
        name = parts[1].strip() if len(parts) > 1 else ""

        if not name:
            params.message = "Usage: .hello <name>"
            return HookResult(strategy=HookStrategy.MODIFY, params=params)

        template = self.get_setting("template", DEFAULT_TEMPLATE)

        try:
            params.message = template.format(name=name)
        except Exception:
            params.message = "Template must contain valid Python format placeholders, for example {name}."

        return HookResult(strategy=HookStrategy.MODIFY, params=params)
