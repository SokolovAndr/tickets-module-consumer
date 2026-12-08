# Tickets-module-consumer
Микросервис для асинхронной обработки событий заказов (Event-Driven Architecture) на Spring Boot.
Читает события из Apache Kafka и сохраняет их в отдельную базу данных (аудит заказов).

## 📋 Описание

Проект представляет собой отдельный микросервис на Java 17, построенный на Maven и Spring Boot 3.2.5.  
Основная задача — слушать топик `order-events-topic` в Apache Kafka, обрабатывать входящие JSON-сообщения об изменениях статуса заказов (создание, оплата, отмена, возврат) и сохранять их в таблицу `orders_audit` в базе PostgreSQL.

Сервис реализован с использованием **Гексагональной архитектуры (Ports & Adapters)**, что обеспечивает чистоту доменной модели и независимость от инфраструктуры.

## 📦 Модули проекта

| Модуль | Назначение                                                                 |
|--------|----------------------------------------------------------------------------|
| `tickets-module-consumer-app` | Точка входа, конфигурация, `application.yml`, зависимости на `impl` и `db` |
| `tickets-module-consumer-impl` | Реализация: Kafka Listener (входящий адаптер), Сервисы, JPA-адаптеры       |
| `tickets-module-consumer-domain` | Чистые доменные модели и порты. Не зависит от Spring и JPA.                |
| `tickets-module-consumer-db` | Только Liquibase-миграции (XML). Java-кода нет                             |

### Зависимости между модулями

```mermaid
graph TD
    APP[tickets-module-consumer-app] --> IMPL[tickets-module-consumer-impl]
    APP --> DB[tickets-module-consumer-db]
    IMPL --> DOMAIN[tickets-module-consumer-domain]
```

## 🛠 Технологии

| Технология                     | Назначение                                            |
|--------------------------------|-------------------------------------------------------|
| ☕ Java 17 + Spring Boot 3.2.5  | Основной язык и фреймворк                             |
| 📦 Maven (wrapper)             | Многомодульная сборка                                 |
| 🐘 PostgreSQL 13               | База данных для аудита заказов         |
| 🐳 Docker Compose              | Запуск стека (БД + Kafka + App)              |
| 🏗 Dockerfile                  | Multi-stage сборка Docker-образа приложения           |
| 🔄 MapStruct 1.5.5             | Генерация мапперов Domain ↔ DTO и JPA Entity |
| 📨 Apache Kafka 3.9.2 | Брокер сообщений для асинхронной передачи событий заказов |
| 📄 Liquibase | Миграции базы данных |


## 🚀 Быстрый старт

### ✅ Требования

| Требование | Версия / Примечание                |
|------------|------------------------------------|
| ☕ JDK | 17+                                |
| 📦 Maven | или встроенный `./mvnw`            |
| 🐳 Docker + Docker Compose | для запуска приложения, БД и kafka |

**⚠️ ВАЖНО:** Для работы консьюмера **основной проект (`tickets-module`) должен быть запущен**, так как консьюмер подключается к его Kafka и использует общую сеть Docker (`tickets-module-project_default`).

### ▶️ Запуск приложения

#### 🐳 Вариант 1: Запуск через Docker Compose (Рекомендуемый)

Этот способ поднимает базу данных и приложение в изолированных контейнерах, подключая их к сети основного проекта.

1. Убедитесь, что основной проект запущен (как минимум Kafka):
   ```bash
   # В папке tickets-module
   docker compose -f docker/compose.yaml up -d kafka
   ```
2. Запустите консьюмер:
    ```# В папке tickets-module-consumer
    docker compose -f docker/compose.yaml up --build -d
    ```
3. Приложение будет доступно на http://localhost:8081 (порт 8080 внутри контейнера).
4. Остановить: docker compose -f docker/compose.yaml down

#### 💻 Вариант 2: Локальный запуск в IDEA (Для разработки)

В этом варианте Docker используется только для БД, а приложение запускается в IDEA (для отладки).

1. Поднимите только БД:
    ```bash
    docker compose -f docker/compose.yaml up -d postgres
    ```

2. Откройте IDEA -> Run -> Edit Configurations. Укажите профиль: local.

3. Запустите ConsumerApplication.java. Приложение подключится к localhost:6464 (БД) и localhost:29092 (Kafka).

### ⚙️ Конфигурация

Проект поддерживает профили Spring:

| Профиль | Назначение |
|------------|------------------------------------|
| application-local.yml | Локальная конфигурация (localhost) |

Настройки БД и Kafka читаются из переменных окружения (с дефолтными значениями для локального запуска):

```yaml
    spring:
        datasource:
            url: ${SPRING_DATASOURCE_URL:jdbc:postgresql://localhost:6464/tickets_module_consumer_db}
        kafka:
            bootstrap-servers: ${SPRING_KAFKA_BOOTSTRAP_SERVERS:localhost:29092}
```

### 📨 Обработка событий (Kafka)

#### Топик
Сервис слушает топик order-events-topic. Формат сообщений — JSON.

#### Группа консьюмеров
group-id: tickets-consumer-group
Настройка auto-offset-reset: earliest гарантирует, что при первом запуске будут прочитаны все накопленные сообщения.

#### Проверка сообщений

```bash
docker exec -it tickets-module-kafka /opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic order-events-topic \
  --from-beginning
```

### 🗄️ База данных

Сервис использует отдельную базу данных tickets_module_consumer_db (порт 6464 при локальном запуске).

#### Миграции

Управляются через Liquibase (tickets-module-consumer-db). При старте приложения автоматически создается таблица orders_audit.

## 👤 Автор

**SokolovAndr** — [GitHub](https://github.com/SokolovAndr)

---

> ⚠️ Проект находится в активной разработке. Структура проекта может меняться.
