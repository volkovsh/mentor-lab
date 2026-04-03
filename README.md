# Mentor Lab — бронирование менторских слотов

Второй портфолио-проект (рядом с **supplyline-procurement**): **Gradle**, **Spring Cloud Gateway**, API на **Spring MVC** с **OAuth2 Resource Server** (проверка JWT) и выдачей токенов через **jjwt**, **Caffeine**, **Resilience4j**, **Kafka**, **RabbitMQ**, **Flyway**, **MapStruct**, **JPA Specification**, **Testcontainers** (PostgreSQL + Kafka).

## Запуск через Docker

```bash
docker compose up --build
```

- **Gateway (точка входа):** http://localhost:8095/  
- API также доступно напрямую: http://localhost:8090/swagger-ui.html  

## Локальная сборка

Нужны PostgreSQL (порт **5434**, БД `mentor_db`, пользователь `mentor`/`mentor`), Kafka (**9093**), RabbitMQ.

```bash
./gradlew clean build
```

## Документация

- [Концепт](CONCEPT.md)  
- [Бэкенд](docs/BACKEND.md)  

## Связанный проект

**SupplyLine** (Maven, микросервисы B2B-снабжения): см. репозиторий `supplyline-procurement`.

## Лицензия

MIT
