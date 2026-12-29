# Video Interest Finder

Плагин для exteraGram с ZwyLib 3.0.0+. Для ZwyLib 3.x нужен exteraGram 12.10.6+; экран настроек работает и без ZwyLib.

## Установка

1. Установите ZwyLib `.elyx`.
2. Установите собранный `VideoInterestFinder.elyx` из корня репозитория.
3. Включите плагин в exteraGram.
4. Откройте **Настройки → Плагины → Video Interest Finder → значок настроек**.

## Меню настроек

В меню можно указать:

- каналы — через запятую;
- дату — нажатием на строку **«Выберите дату»** открывается системный календарь Android;
- цель пересылки — `@username`, числовой ID или пустое поле для Saved Messages.

Поиск находит **все видео за выбранный день в UTC**.

Кнопка **«Сохранить настройки»** применяет значения полей. Кнопка **«Найти видео»** запускает поиск без команд в чате и показывает прогресс по каналам в строке **«Статус»**. Для запуска поиска из меню нужна ZwyLib 3.0.0+.

## Команды

- `/addchannel @channel` — добавить канал; также поддерживаются числовой ID диалога и ссылка `t.me`.
- `/settarget @user` — выбрать цель пересылки; без аргумента используется Saved Messages.
- `/findvideos` — найти видео за выбранный в календаре день и переслать их.

Канал должен быть доступен аккаунту. Для числового ID диалог должен быть известен клиенту; для `@username` и ссылки `t.me` плагин выполняет `contacts.resolveUsername`.

## Сборка и тесты

```bash
python VideoInterestFinder/build_plugin.py
PYTHONPATH=VideoInterestFinder python -m unittest discover -s VideoInterestFinder/tests -v
```

Документация ZwyLib: https://zwylib-docs.vercel.app/
