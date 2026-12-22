# Media Portal

Система управления контентом для мультиформатного медиапортала.

Проект предоставляет REST API для управления статьями, видео, подкастами и эпизодами подкастов.

## Технологии

- Java 21
- Spring Boot 4.0.11
- Maven
- Spring Data JPA и Hibernate
- PostgreSQL 17
- Flyway
- Bean Validation
- Springdoc OpenAPI / Swagger UI
- JUnit 5, Mockito, MockMvc

## Архитектура

Проект построен с разделением на основные слои:

- **Controller** — обработка HTTP-запросов.
- **Service** — бизнес-логика приложения.
- **Repository** — взаимодействие с базой данных.
- **Entity** — сущности базы данных.
- **DTO** — объекты для передачи данных через API.
- **Exception** — обработка ошибок.

## Реализованные возможности

Для каждой основной сущности реализованы CRUD-операции:

- Статьи (Articles).
- Видео (Videos).
- Подкасты (Podcasts).
- Эпизоды подкастов (Episodes).

Дополнительно реализованы:
- Валидация входных данных.
- Единый формат ответов об ошибках.
- Обработка отсутствующих записей.
- Проверка уникальности номера эпизода в рамках подкаста.
- Миграции базы данных с помощью Flyway.
- Документация API через Swagger UI.

## Запуск локально

### Требования

- Java 21.
- Maven.
- PostgreSQL 17.

### Подготовка базы данных

Создайте базу данных PostgreSQL:

`media_portal`

Укажите переменную окружения `DB_PASSWORD`, содержащую пароль пользователя PostgreSQL.

### Запуск приложения

Из корневой папки проекта выполните:

```bash
mvn spring-boot:run
```

Также приложение можно запустить через IntelliJ IDEA, выполнив класс `MediaPortalApplication`.

Flyway автоматически применит миграции при запуске приложения. Hibernate проверит соответствие сущностей структуре базы данных.

После запуска API будет доступно по адресу:

`http://localhost:8080`

## Swagger UI

Документация API:

`http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

`http://localhost:8080/v3/api-docs`

## Запуск через Docker Compose

1. Создайте файл `.env` на основе `.env.example`.
2. Укажите в нём пароль PostgreSQL:

```dotenv
DB_PASSWORD=your_password
```

3. Выполните команду:

```bash
docker compose up --build
```

После запуска Swagger UI будет доступен по адресу:

`http://localhost:8080/swagger-ui/index.html`

Для остановки контейнеров используйте:

```bash
docker compose down
```

Для удаления контейнеров вместе с данными PostgreSQL:

```bash
docker compose down -v
```


## Тестирование

Для запуска тестов выполните:

```bash
mvn test
```

Интеграционные тесты используют отдельную базу данных PostgreSQL:

`media_portal_test`

Перед запуском тестов необходимо создать эту базу данных и настроить переменную окружения `DB_PASSWORD`.

## Postman

В корне проекта находится коллекция:

`Media Portal API.postman_collection.json`

Для использования:

1. Откройте Postman.
2. Нажмите Import.
3. Выберите JSON-файл коллекции.
4. Запустите приложение.
5. Выполняйте запросы из коллекции.

Коллекция содержит запросы для работы со статьями, видео, подкастами и эпизодами.

## Структура проекта

```text
src
├── main
│   ├── java/ru/mediaportal
│   │   ├── controller
│   │   ├── dto
│   │   ├── entity
│   │   ├── exception
│   │   ├── repository
│   │   └── service
│   └── resources
│       └── db/migration
└── test
    ├── java/ru/mediaportal
    │   ├── controller
    │   └── service
    └── resources
```
