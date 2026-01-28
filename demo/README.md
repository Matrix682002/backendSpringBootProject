# Journal Entry API

A **Spring Boot** REST API for a personal journal application with JWT authentication, role-based access, weather integration, and sentiment tracking.

## Tech Stack

- **Java 17** · **Spring Boot 3.3**
- **MongoDB** (Spring Data MongoDB)
- **Redis** (caching)
- **Apache Kafka**
- **Spring Security** + **JWT**
- **Lombok** · **Logback**

## Features

- User signup/login with JWT
- CRUD for journal entries (per user)
- User profile and weather by city
- Admin: list users, create admin, clear cache
- Sentiment on entries; optional weekly email reports
- Scheduled cache refresh

## Prerequisites

- Java 17+
- Maven 3.6+
- MongoDB
- Redis
- Kafka (optional)

## Configuration

Sensitive settings are read from **environment variables**. Set before running:

- `MONGODB_URI` – MongoDB connection string  
- `MONGODB_DATABASE` – database name (default: `journaldb`)  
- `REDIS_HOST`, `REDIS_PORT`, `REDIS_PASSWORD` – Redis  
- `MAIL_USERNAME`, `MAIL_PASSWORD` – SMTP (e.g. Gmail)  
- `WEATHER_API_KEY` – weather API key  
- `JWT_SECRET` – JWT signing key (min 64 chars for HMAC-SHA256)  
- `SERVER_PORT` – server port (default dev: 8080)

Dev profile uses localhost defaults where applicable.

## Build & Run

```bash
./mvnw clean install
./mvnw spring-boot:run
```

Default profile: `dev`. For production:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

## Project Structure

```
src/main/java/com/example/demo/
├── controller/     # REST endpoints (public, user, journal, admin)
├── service/        # Business logic & repositories
├── entity/         # MongoDB documents
├── config/         # Security, Kafka, Redis
├── filter/         # JWT filter
└── utils/          # JWT util
```

## API Overview

| Area        | Endpoints / Purpose                          |
|------------|-----------------------------------------------|
| Public     | `/public/health-check`, `/public/signup`, `/public/login` |
| User       | `GET/PUT/DELETE /user` (profile, weather)    |
| Journal    | `GET/POST /journal`, `GET/PUT/DELETE /journal/id/{id}` |
| Admin      | `GET /admin/all-users`, `POST /admin/create-admin-user`, `GET /admin/clear-app-cache` |

Protected routes use header: `Authorization: Bearer <JWT>`.

## License

MIT
