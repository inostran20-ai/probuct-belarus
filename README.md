# Probuct Belarus — exteraGram plugin

Starter plugin for [exteraGram](https://github.com/exteraSquad/exteraGram), written in Python on top of the official plugin SDK.

## What it does

The plugin registers an outgoing-message hook and rewrites `.hello <name>` commands into a configurable greeting. The template can be changed in the plugin settings inside exteraGram.

## Requirements

- exteraGram **12.5.1+** with the plugin engine enabled (`exteraGram Preferences > Plugins`) and developer mode turned on
- SDK **1.4.4.3+**
- Python 3.10+ for local syntax checks

## Repository layout

```
probuct_belarus.py   plugin entry point (filename == __id__ + ".py")
```

## Install on device

1. Enable the plugin engine and developer mode in exteraGram.
2. Copy the plugin file to the device:

   ```
   adb push probuct_belarus.py /data/user/0/com.exteragram.messenger/files/plugins/probuct_belarus.py
   ```

3. Reload the plugin in `exteraGram Preferences > Plugins`.

## Local development

- Keep metadata (`__id__`, `__name__`, `__version__`, ...) as plain top-level constants: the loader parses them with `AST`.
- For imports and autocomplete, point your IDE at the `src/` directory of the [exteraGram repository](https://github.com/exteraSquad/exteraGram) (`plugins-pysdk`).
- The built-in dev server can be reached via:

  ```
  adb forward tcp:42690 localabstract:exteragram_devserver
  ```

## Syntax check

```
python -m py_compile probuct_belarus.py
```

## Documentation

Official docs: <https://plugins.exteragram.app>

Useful pages:

- [First Plugin](https://plugins.exteragram.app/docs/first-plugin)
- [Plugin Class](https://plugins.exteragram.app/docs/plugin-class)
- [Plugin Settings](https://plugins.exteragram.app/docs/plugin-settings)
- [Client Utilities](https://plugins.exteragram.app/docs/client-utilities)
