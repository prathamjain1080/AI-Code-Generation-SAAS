# AppForge

A Spring AI backend streams React code edits, stores project files in MinIO and launches Kubernetes previews.

**Before setup** replace hardcoded secrets with environment references and rotate any exposed credentials. See [Environment Variables](#environment-variables).

<!-- Stream an edit and show the resulting file diff. Save as docs/demo.gif and uncomment the next line. -->
<!-- ![Stream an edit and show the resulting file diff.](docs/demo.gif) -->

## Get the code

```sh
git clone https://github.com/prathamjain1080/AI-Code-Generation-SAAS.git
cd AI-Code-Generation-SAAS
```

## Features

- Email/password signup and login with JWT authentication
- Project CRUD and soft deletion
- Project roles: owner, editor, and viewer
- MinIO-backed starter templates and generated files
- Spring AI streaming over server-sent events (SSE)
- LLM file-reading tool and structured file-edit parsing
- PostgreSQL chat, subscription, and usage metadata
- Stripe Checkout, Billing Portal, and webhook processing
- Kubernetes preview runner allocation with Redis routing
- OpenAPI dependency and Swagger-generated schema endpoint

## Architecture

AppForge is a layered modular monolith.

```mermaid
flowchart LR
    Client -->|"REST, JWT, SSE"| API["Spring Boot API"]
    API --> PG[("PostgreSQL")]
    API --> MINIO[("MinIO")]
    API --> REDIS[("Redis")]
    API --> AI["OpenRouter / OpenAI API"]
    API --> STRIPE["Stripe"]
    API --> K8S["Kubernetes API"]
```

The controller layer delegates to domain service interfaces. Service implementations use Spring Data repositories and adapters for Stripe, MinIO, Spring AI, Redis, and Kubernetes.

## Technology Stack

| Area | Technology |
|---|---|
| Runtime | Java 21, Spring Boot 4.0.4 |
| HTTP | Spring Web MVC, Reactor SSE |
| Persistence | Spring Data JPA / Hibernate, PostgreSQL |
| Security | Spring Security, BCrypt, JJWT 0.12.6 |
| AI | Spring AI 2.0.0-M1, OpenAI-compatible OpenRouter endpoint |
| Storage | MinIO 8.6.0 |
| Billing | Stripe Java 31.3.0 |
| Preview | Fabric8 Kubernetes Client 7.3.1, Redis |
| Mapping | MapStruct 1.6.x, Lombok |
| Build | Maven Wrapper |

## Project Structure

```text
src/main/java/com/pratham/app/AppForge/
|-- config/       Provider and framework beans
|-- controller/   REST and SSE endpoints
|-- dto/          Request and response contracts
|-- entity/       JPA models
|-- enums/        Roles, permissions, and states
|-- error/        API errors and exception handling
|-- k8s/          Current local preview manifests
|-- llm/          Prompt, advisor, parser, and tools
|-- mapper/       MapStruct mappings
|-- repository/   Spring Data repositories
|-- security/     JWT and project authorization
`-- service/      Interfaces and implementations
```

## Data Model

PostgreSQL stores users, projects, memberships, project file metadata, chats/events, plans, subscriptions, and daily token usage. MinIO stores project file bytes.

```mermaid
erDiagram
    USERS ||--o{ PROJECT_MEMBERS : joins
    PROJECTS ||--o{ PROJECT_MEMBERS : has
    PROJECTS ||--o{ PROJECT_FILES : contains
    USERS ||--o{ CHAT_SESSION : owns
    PROJECTS ||--o{ CHAT_SESSION : scopes
    CHAT_SESSION ||--o{ CHAT_MESSAGE : contains
    CHAT_MESSAGE ||--o{ CHAT_EVENT : emits
    USERS ||--o{ SUBSCRIPTION : purchases
    PLAN ||--o{ SUBSCRIPTION : defines
```

The current project uses Hibernate `ddl-auto: update`; introduce Flyway migrations before production.

## API Overview

| Area | Main endpoints |
|---|---|
| Authentication | `POST /api/auth/signup`, `POST /api/auth/login`, `GET /api/auth/me` |
| Projects | `/api/projects`, `/api/projects/{id}` |
| Members | `/api/projects/{projectId}/members` |
| Files | `/api/projects/{projectId}/files` |
| AI chat | `POST /api/chat/stream`, `GET /api/chat/projects/{projectId}` |
| Billing | `/api/plans`, `/api/me/subscription`, `/api/payments/*` |
| Stripe webhook | `POST /webhooks/payment` |
| Dashboard/usage | `/api/dashboard`, `/api/usage/today` |


## Authentication and Authorization

Send the token returned by signup/login with protected requests:

```http
Authorization: Bearer <access-token>
```

JWT access tokens are currently HMAC-signed and expire after 100 minutes. Project permissions are loaded from `project_members` at method invocation. The current file-read and deploy APIs are missing project-level authorization; do not expose the service until those checks are added.

## Prerequisites

- JDK 21
- Docker with Compose
- A Redis server on port 6379
- A MinIO `starter-projects` bucket containing the prefix `react-vite-tailwind-starter/`
- A MinIO `projects` bucket
- OpenRouter/OpenAI-compatible credentials
- Stripe test credentials and products/prices
- Kubernetes access only when testing previews

## Environment Variables

The supplied source hardcodes credentials. Replace YAML secrets with environment placeholders and rotate every value that appeared in the archive.

| Variable | Purpose | Example |
|---|---|---|
| `SPRING_DATASOURCE_URL` | PostgreSQL JDBC URL | `jdbc:postgresql://localhost:9010/pgvector-test` |
| `SPRING_DATASOURCE_USERNAME` | Database user | `AppForge` |
| `SPRING_DATASOURCE_PASSWORD` | Database password | `<secret>` |
| `SPRING_DATA_REDIS_HOST` | Redis host | `localhost` |
| `SPRING_DATA_REDIS_PORT` | Redis port | `6379` |
| `SPRING_AI_OPENAI_API_KEY` | OpenRouter/provider key | `<secret>` |
| `SPRING_AI_OPENAI_BASE_URL` | Provider base URL | `https://openrouter.ai/api` |
| `JWT_SECRET_KEY` | At least 256-bit HMAC secret | `<secret>` |
| `STRIPE_API_SECRET` | Stripe secret key | `<secret>` |
| `STRIPE_WEBHOOK_SECRET` | Stripe signing secret | `<secret>` |
| `CLIENT_URL` | Frontend callback base | `http://localhost:8080` |
| `MINIO_URL` | MinIO API URL | `http://localhost:9000` |
| `MINIO_ACCESS_KEY` | MinIO key | `<secret>` |
| `MINIO_SECRET_KEY` | MinIO secret | `<secret>` |
| `MINIO_PROJECT_BUCKET` | Generated-file bucket | `projects` |

Spring maps uppercase underscore environment variables to the corresponding dotted properties.

## Local Development

1. Start PostgreSQL and MinIO:

   ```bash
   docker compose -f services.docker-compose.yml up -d
   ```

2. Start Redis separately because the supplied Compose file does not define it:

   ```bash
   docker run --name AppForge-redis --rm -p 6379:6379 redis:7-alpine
   ```

3. Create the MinIO buckets and upload the expected starter prefix.

4. Export rotated development credentials using the variables above.

5. Run the application:

   ```bash
   ./mvnw spring-boot:run
   ```


## Build and Test

```bash
./mvnw clean verify
java -jar target/AppForge-0.0.1-SNAPSHOT.jar
```

The archive has only one context-load test and no coverage configuration. Add Testcontainers-based PostgreSQL, Redis, and MinIO integration tests before relying on `verify` as a release gate.

## Docker

`services.docker-compose.yml` supplies local PostgreSQL/pgvector and MinIO. It does not build the API and does not start Redis. No application Dockerfile is included.

A production API image should use a reproducible Maven build stage and a non-root Java 21 runtime, expose only the API port, include health checks, and receive all secrets at runtime.

## Kubernetes

Current manifests under `src/main/java/.../k8s/` are local preview infrastructure, not production application deployment. They include a Redis instance, a warm Node runner pool, a proxy, and a network policy.


## Monitoring and Logging

The current application uses SLF4J and enables verbose Hibernate/Spring AI logging. Disable SQL and prompt content in production.

## Proposed roadmap

- [ ] Test interrupted streams and recovery from partial edits.
