# MarketPulse

AI-ready stock market news aggregation platform that ranks news by market impact instead of publication time.

## Architecture

MarketPulse is a modular monolith:

- `apps/backend`: Java 21, Spring Boot 3.5, PostgreSQL, Flyway, JPA, JWT security, OpenAPI, Actuator, Micrometer.
- `apps/web`: Next.js 15 App Router, TypeScript, TailwindCSS, Zustand, TanStack Query.
- `apps/extension`: Chrome Manifest V3 popup built with React and TypeScript.
- `packages/types`: shared TypeScript API types.
- `packages/shared`: shared constants and API helpers.
- `packages/ui`: small shared UI primitives for the web and extension.
- `infra`: local Docker and monitoring configuration.
- `docs`: requirements, architecture, and API notes.

## Development

```bash
cd marketpulse
docker compose up --build
```

Backend Swagger UI: `http://localhost:8080/swagger-ui/index.html`

Web app: `http://localhost:3000`

PgAdmin: `http://localhost:5050`

