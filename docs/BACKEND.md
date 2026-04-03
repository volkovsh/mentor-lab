# Mentor Lab — бэкенд

## Модули

| Модуль      | Порт | Стек |
|-------------|------|------|
| `gateway`   | 8095 | Spring Cloud Gateway → прокси на `mentor-api` |
| `mentor-api`| 8090 | Spring Boot, JPA, Security OAuth2 Resource Server, Kafka, RabbitMQ |

## Аутентификация

1. `POST /api/auth/register` — тело: `email`, `password`, `role` (`MENTOR` \| `STUDENT`), `displayName?`, `specialty?` (обязательно для MENTOR).  
2. `POST /api/auth/login` — ответ: `{ "token", "type": "Bearer" }`.  
3. Защищённые методы: заголовок `Authorization: Bearer <jwt>`.

Токен подписан **HS256** (jjwt). **Resource Server** валидирует тот же секрет через `NimbusJwtDecoder` (`mentorlab.jwt.secret`).

## Основные эндпоинты

| Метод | Путь | Доступ |
|-------|------|--------|
| POST | `/api/auth/register` | публично |
| POST | `/api/auth/login` | публично |
| GET | `/api/mentors` | публично, query `specialty?` |
| GET | `/api/mentors/{id}` | публично |
| GET | `/api/mentors/stats/specialty-prefix` | публично |
| GET | `/api/slots/hints?mentorEmail=` | публично, **Resilience4j** + fallback слотов |
| POST | `/api/bookings` | JWT, роль **STUDENT** |
| GET | `/api/bookings/{id}` | JWT |

## Инфраструктура

- **PostgreSQL** + **Flyway** (`db/migration`).  
- **Caffeine** — кэш карточки ментора (`@Cacheable`).  
- **RabbitMQ** — exchange `mentorlab.bookings`, routing `booking.created`.  
- **Kafka** — топик `mentorlab.bookings`; в приложении есть `@KafkaListener` (лог демо).  
- **Resilience4j** — circuit breaker `externalCalendar` для вызова несуществующего HTTP-календаря (`127.0.0.1:19999`), fallback возвращает слоты `10:00`, `14:00`, `16:00`.

## Тесты

- Юнит: Mockito (`MentorServiceTest`).  
- Интеграция: `MentorInfrastructureIT` — Testcontainers **PostgreSQL + Kafka** (без Docker тест пропускается).

## Переменные Docker

См. `docker-compose.yml`: `SPRING_DATASOURCE_*`, `SPRING_KAFKA_BOOTSTRAP_SERVERS`, `SPRING_RABBITMQ_HOST`, `MENTOR_API_URI` для gateway.
