# Rick and Morty Android App

Нативное Android приложение для просмотра персонажей и эпизодов сериала "Rick and Morty" с использованием [Rick and Morty API](https://rickandmortyapi.com/).

## Технический стек

| Технология | Назначение |
|------------|------------|
| **Kotlin** | Основной язык программирования |
| **Jetpack Compose** | UI-фреймворк |
| **MVVM + Clean Architecture** | Архитектура приложения |
| **Hilt** | Внедрение зависимостей (DI) |
| **Retrofit + OkHttp** | Сетевые запросы |
| **Room** | Локальная база данных (offline-режим) |
| **Glide** | Загрузка изображений |
| **Navigation Component** | Навигация между экранами |
| **Coroutines + Flow** | Асинхронное программирование |

## Архитектура

Приложение построено на принципах **Clean Architecture** с разделением на три слоя:

```
┌─────────────────────────────────────────────────────────┐
│                    PRESENTATION                         │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐      │
│  │   Screens   │  │  ViewModels │  │    State    │      │
│  └─────────────┘  └─────────────┘  └─────────────┘      │
├─────────────────────────────────────────────────────────┤
│                      DOMAIN                             │
│  ┌─────────────┐  ┌─────────────┐                       │
│  │   UseCases  │  │   Models    │                       │
│  └─────────────┘  └─────────────┘                       │
├─────────────────────────────────────────────────────────┤
│                       DATA                              │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐      │
│  │ Repositories│  │     API     │  │   Database  │      │
│  └─────────────┘  └─────────────┘  └─────────────┘      │
└─────────────────────────────────────────────────────────┘
```

## Структура проекта

```
app/src/main/java/com/rickandmorty/
├── data/
│   ├── local/
│   │   ├── dao/           # Room DAO интерфейсы
│   │   ├── entity/        # Room Entity классы
│   │   └── database/      # Room Database
│   ├── remote/
│   │   ├── api/           # Retrofit API интерфейсы
│   │   └── dto/           # Data Transfer Objects
│   ├── mapper/            # Мапперы DTO ↔ Entity ↔ Domain
│   └── repository/        # Repository реализации
├── domain/
│   ├── model/             # Доменные модели
│   ├── repository/        # Repository интерфейсы
│   └── usecase/           # Business Logic UseCases
├── presentation/
│   ├── episodes/          # Экран списка эпизодов
│   ├── episode_detail/    # Детали эпизода
│   ├── character_detail/  # Детали персонажа
│   ├── character_search/  # Поиск персонажей
│   ├── common/           # Общие UI компоненты
│   └── navigation/        # Navigation Graph
├── di/                    # Hilt DI модули
└── ui/theme/              # Тема приложения
```

## Экраны

### 1. Список эпизодов
- Отображение всех эпизодов сериала
- Информация: название, код эпизода (S01E01), дата выхода
- Пагинация (бесконечный скроллинг)
- Pull-to-refresh для обновления данных

### 2. Детали эпизода
- Полная информация об эпизоде
- Список персонажей, участвующих в эпизоде
- Pull-to-refresh для обновления данных

### 3. Детали персонажа
- Фото персонажа
- Имя, статус (Alive/Dead/Unknown)
- Вид, пол, локация
- Pull-to-refresh для обновления данных

### 4. Поиск персонажей
- Поиск по имени с debounce (500ms)
- Пагинация результатов поиска
- Pull-to-refresh для обновления данных

## Особенности

### Стратегия данных: Database First
```
1. Загрузка данных → Показ из Room → Обновление из API → Сохранение в Room
2. При ошибке сети → Отображение кэшированных данных
3. Retry кнопка → Повторная попытка загрузки
```

### Обработка ошибок
- Отображение ошибок с кнопкой "Retry"
- Состояние загрузки с индикатором прогресса
- Пустые состояния для отсутствующих данных

### Навигация
- Bottom Navigation с двумя вкладками: Episodes и Characters
- Детальные экраны с кнопкой "Назад"
- Переход между персонажами из разных экранов

## API Endpoints

Используется [Rick and Morty API](https://rickandmortyapi.com/):

| Метод | Endpoint | Описание |
|-------|----------|----------|
| GET | `/api/character` | Получить всех персонажей |
| GET | `/api/character/{id}` | Получить персонажа по ID |
| GET | `/api/character/?name={name}` | Поиск персонажей |
| GET | `/api/episode` | Получить все эпизоды |
| GET | `/api/episode/{id}` | Получить эпизод по ID |

## Запуск проекта

1. Клонировать репозиторий
2. Открыть проект в Android Studio
3. Собрать проект: `Build → Make Project` или `./gradlew assembleDebug`
4. Запустить на эмуляторе или устройстве

## Требования

- Android Studio Hedgehog (2023.1.1) или новее
- JDK 17+
- Android SDK 36
- Минимальная версия Android: API 26 (Android 8.0)

## Зависимости

### Core
- AndroidX Core KTX
- AndroidX Lifecycle (ViewModel, Runtime)
- Kotlin Coroutines

### UI
- Jetpack Compose BOM 2024.09.00
- Material 3
- Navigation Compose

### DI
- Hilt 2.51.1
- Hilt Navigation Compose

### Network
- Retrofit 2.11.0
- OkHttp 4.12.0
- Gson

### Database
- Room 2.6.1

### Image Loading
- Glide 4.16.0
- Glide Compose
