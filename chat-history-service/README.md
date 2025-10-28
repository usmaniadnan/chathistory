# Chat History Service (Spring Boot)

This project is a production-minded scaffold for a Chat History microservice using Spring Boot, PostgreSQL, API-key auth, rate limiting, and Swagger docs.

## Quick start (local)

1. Copy `.env.example` to `.env` and adjust values.
2. Start PostgreSQL (e.g., using docker-compose) and the app.

Using Docker (requires Docker + docker-compose):

```bash
# build and start services
docker compose up --build
```

App will be available on `http://localhost:8080`.

## APIs

- `POST /api/sessions` — create a session
- `GET /api/sessions/{id}` — get session metadata
- `GET /api/sessions/{id}/messages` — get messages (pagination supported)
- `PATCH /api/sessions/{id}/rename?title=...` — rename
- `PATCH /api/sessions/{id}/favorite?favorite=true` — mark favorite
- `DELETE /api/sessions/{id}` — delete session
- `POST /api/sessions/{sessionId}/messages` — add message

All APIs require header `X-API-KEY: <your-key>`

Swagger UI: `http://localhost:8080/swagger-ui/index.html`

Health: `http://localhost:8080/actuator/health`

## Files of interest
- `src/main/java/...` — Java sources
- `src/main/resources/application.yml` — configuration
- `Dockerfile`, `docker-compose.yml` — containers

## .env.example
See `.env.example` in repository.
