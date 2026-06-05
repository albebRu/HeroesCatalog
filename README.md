# Heroes Catalog App

Приложение для просмотра каталога супергероев с фильтрацией по студиям и системой избранного.

## Функционал
- **Главный экран**: Список героев с пагинацией (кешируется в БД), фильтрация через Dropdown (DC, Marvel, Image, Dark Horse). Избранные герои всегда вверху.
- **Экран деталей**: Биография, характеристики (Powerstats) и кнопка переключения статуса "Избранное".
- **Offline-first**: Данные загружаются из API и сохраняются в SQLDelight.

## Стек технологий
- **UI**: Jetpack Compose
- **Architecture**: MVVM, Clean Architecture, Multi-module (feature-based)
- **DI**: Koin
- **Database**: SQLDelight
- **Network**: Retrofit + OkHttp
- **Image Loading**: Coil

## Структура модулей
- `:app` — Точка входа, навигация, DI configuration.
- `:feature-list` — Экран списка героев.
- `:feature-details` — Экран биографии.
- `:domain` — Бизнес-логика, модели, интерфейсы репозиториев, UseCases.
- `:data` — Реализация репозиториев.
- `:network` — API сервисы и DTO.
- `:database` — SQLDelight схемы и Driver.
- `:core` — Общие компоненты и утилиты.

## Сборка и запуск
1. Склонируйте репозиторий.
2. Выполните Gradle Sync.
3. Запустите задачу `./gradlew assembleDebug` для генерации APK.
4. APK будет доступен в корне проекта под именем `app-debug.apk`.

## Скриншоты
<img width="372" height="812" alt="изображение" src="https://github.com/user-attachments/assets/5d7992d4-6d56-43e9-acf5-0e9d5552da9c" />
<img width="374" height="782" alt="изображение" src="https://github.com/user-attachments/assets/7a124464-ca95-484a-9bb6-a6822411683a" />

