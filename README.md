# PlaylistMaker

Android-приложение для поиска музыки через iTunes API, сохранения треков в избранное и управления плейлистами.

## Функциональность

- Поиск треков через iTunes API с историей запросов
- Воспроизведение 30-секундного превью трека
- Добавление и удаление треков из избранного
- Создание плейлистов с названием, описанием и обложкой
- Добавление и удаление треков из плейлистов
- Тёмная и светлая тема с сохранением выбора

## Технологический стек

- **Kotlin** 2.0.21
- **Jetpack Compose** (BOM 2024.09.00)
- **Android SDK**: minSdk 29 · targetSdk 36 · compileSdk 36
- **Android Gradle Plugin** 8.13.2
- **Navigation Compose** 2.9.6
- **Room** 2.7.2 — хранение треков, плейлистов и связей
- **DataStore Preferences** 1.1.7 — история поиска и тема
- **Retrofit** 3.0.0 + Gson — запросы к iTunes API
- **Coil** 2.7.0 — загрузка изображений
- **Coroutines / Flow** — асинхронность и реактивное состояние

## Требования

- **Android Studio** Meerkat 2025.1.1 или новее
- **JDK** 11
- Устройство или эмулятор с Android 10+ (API 29)

## Сборка и запуск

1. Клонируйте репозиторий:
   ```
   git clone <ссылка на репозиторий>
   ```
2. Откройте проект в Android Studio: **File → Open** → выберите папку проекта.
3. Дождитесь завершения синхронизации Gradle (статус внизу экрана).
4. Подключите устройство или запустите эмулятор (API 29+).
5. Нажмите **Run → Run 'app'** (или `Shift+F10`).

## Структура проекта

```
app/src/main/java/com/practicum/playlistmaker/
├── creator/          # Ручной DI (Creator)
├── data/
│   ├── db/           # Room: entities, DAOs, AppDatabase
│   ├── dto/          # Retrofit-модели и маппинг
│   ├── network/      # Репозитории, Retrofit, модели домена
│   ├── preferences/  # DataStore история поиска
│   └── storage/      # Хранение обложек плейлистов
├── domain/api/       # Интерфейсы репозиториев
└── ui/
    ├── activity/     # MainActivity
    ├── favorites/    # Экран избранного
    ├── main/         # Главный экран
    ├── navigation/   # PlaylistHost, маршруты
    ├── player/       # Экран плеера + PlayerViewModel
    ├── playlist/     # Плейлисты, создание, детали
    ├── search/       # Поиск + SearchViewModel
    ├── settings/     # Настройки
    ├── theme/        # Тема, цвета, Typography, ThemeViewModel
    └── utils/        # Общие UI-компоненты
```
