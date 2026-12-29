# Video Interest Finder

Плагин для exteraGram 12.10.6+ с установленной ZwyLib 3.2.1+.

## Установка

1. Установите ZwyLib `.elyx`.
2. Установите собранный `VideoInterestFinder.elyx` из корня репозитория.
3. Включите плагин в exteraGram.

## Меню настроек

Откройте настройки плагина в exteraGram. В меню можно указать:

- каналы — по одному на строку;
- примеры интересов — по одному на строку;
- даты начала и окончания в формате `YYYY-MM-DD` (UTC);
- цель пересылки — `@username`, числовой ID или пустое поле для Saved Messages.

Значения меню синхронизируются с командами и сохраняются автоматически.

## Команды

- `/addchannel @channel` — добавить канал; также поддерживаются числовой ID диалога и ссылка `t.me`.
- `/setdate 2026-01-27 2026-01-28` — задать диапазон дат в UTC.
- `/addinterest "пример 1" "пример 2" "пример 3"` — добавить не менее трёх примеров для поиска ключевых слов.
- `/settarget @user` — выбрать цель пересылки; без аргумента используется Saved Messages.
- `/findvideos` — найти видео за диапазон дат и переслать подходящие сообщения.

Канал должен быть доступен аккаунту. Для числового ID диалог должен быть известен клиенту; для `@username` и ссылки `t.me` плагин выполняет `contacts.resolveUsername`.

## Сборка и тесты

```bash
python VideoInterestFinder/build_plugin.py
PYTHONPATH=VideoInterestFinder python -m unittest discover -s VideoInterestFinder/tests -v
```

Документация ZwyLib: https://zwylib-docs.vercel.app/
