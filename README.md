# Media Portal

Система управления контентом для мультиформатного медиапортала.

Проект предоставляет REST API для управления статьями, видео, подкастами и эпизодами подкастов.

# ДЕМОНСТРАЦИОННЫЙ СЦЕНАРИЙ В КОНЦЕ ФАЙЛА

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
- Testcontainers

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
- PostgreSQL 17.

### Подготовка базы данных

Создайте базу данных PostgreSQL:

`media_portal`

Укажите переменную окружения `DB_PASSWORD`, содержащую пароль пользователя PostgreSQL.

### Запуск приложения

Из корневой папки проекта выполните:

```bash
./mvnw spring-boot:run
```

В Windows используйте:

```powershell
.\mvnw.cmd spring-boot:run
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

### Подготовка

1. Создайте файл `.env` на основе `.env.example`.
2. Укажите в нём пароль PostgreSQL:

```dotenv
DB_PASSWORD=your_password
```

### Запуск

Из корневой папки проекта выполните:

```bash
docker compose up --build
```

Docker Compose запустит приложение и PostgreSQL. Приложение дождётся готовности базы данных перед запуском.

После запуска Swagger UI будет доступен по адресу:

`http://localhost:8080/swagger-ui/index.html`

### Остановка

Для остановки контейнеров:

```bash
docker compose down
```

Для удаления контейнеров вместе с данными PostgreSQL:

```bash
docker compose down -v
```

## Тестирование

Для запуска всех тестов выполните:

```bash
./mvnw clean test
```

В Windows:

```powershell
.\mvnw.cmd clean test
```

Проект содержит модульные, контроллерные и интеграционные тесты.

Интеграционные тесты используют Testcontainers, который автоматически запускает PostgreSQL 17 в Docker. Flyway применяет миграции к тестовой базе данных, после завершения тестирования контейнер удаляется.

**Перед запуском тестов необходимо, чтобы Docker был установлен и запущен. Создавать отдельную базу данных PostgreSQL вручную не требуется.**

## Postman

В корне проекта находится коллекция:

`Media Portal API.postman_collection.json`

Для использования:

1. Откройте Postman.
2. Нажмите Import.
3. Выберите JSON-файл коллекции.
4. Запустите приложение.
5. Откройте Collection Runner и запустите коллекцию.

Коллекция содержит запросы для работы со статьями, видео, подкастами и эпизодами.

## Демонстрационный сценарий

Для проверки работоспособности проекта рекомендуется выполнить следующие действия.

### 1. Запуск тестов

В корневой папке проекта выполните:

```bash
./mvnw clean test
```

Ожидаемый результат:

```text
Tests run: 59, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

### 2. Запуск приложения и базы данных

Убедитесь, что создан файл `.env` с паролем PostgreSQL, затем выполните:

```bash
docker compose up --build -d
```

### 3. Проверка контейнеров

Выполните:

```bash
docker compose ps
```

Убедитесь, что контейнеры приложения и PostgreSQL запущены.

### 4. Проверка API через Postman

Импортируйте коллекцию `Media Portal API.postman_collection.json` в Postman.

Откройте Collection Runner и запустите все запросы коллекции.

Успешное выполнение запросов подтвердит работу CRUD-операций для всех четырёх сущностей.

### 5. Проверка Swagger UI

Откройте в браузере:

`http://localhost:8080/swagger-ui/index.html`

Убедитесь, что отображается документация API и доступны описания реализованных endpoints.

### 6. Остановка проекта

После завершения проверки выполните:

```bash
docker compose down
```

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
    │   ├── config
    │   ├── controller
    │   └── service
    └── resources
```
