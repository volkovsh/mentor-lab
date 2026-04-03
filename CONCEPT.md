# Mentor Lab

## Идея

Платформа для **записи на менторские сессии**: ментор указывает специализацию, студент бронирует слот по теме. События уходят в **RabbitMQ** (уведомления, CRM) и **Kafka** (аналитика, интеграции).

## Почему отдельный репозиторий от SupplyLine

- **SupplyLine** — Maven, Redis, QueryDSL, OpenFeign между сервисами, B2B-домен.  
- **Mentor Lab** — **Gradle**, **API Gateway**, **OAuth2 Resource Server**, **Caffeine**, **Resilience4j**, интеграционные тесты с **Kafka Testcontainers**.

Вместе закрывают разные типичные требования в вакансиях Java / Spring.

## Роли

| Роль    | Возможности                          |
|---------|--------------------------------------|
| MENTOR  | Профиль со специализацией            |
| STUDENT | Создание бронирования (`POST /api/bookings`) |

JWT содержит claim `roles` с префиксом `ROLE_` для Spring Security.
