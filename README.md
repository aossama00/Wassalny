# Wassalny – وصلني

Wassalny helps passengers in Egypt find the best public-transport routes, rides and the fastest way to reach their destination (Metro, buses, microbuses, trams, …).

| Layer     | Tech                                   |
|-----------|----------------------------------------|
| Web       | Angular (`Frontend/`)                  |
| API       | Java 25, Spring Boot 4 (`Backend/`)    |
| Database  | Oracle (FREEPDB1), Flyway migrations   |
| API docs  | springdoc-openapi (OpenAPI 3 + Swagger UI) |

The backend is a versioned REST API (`/api/v1`) designed to be reused unchanged by the upcoming iOS and Android apps.

## Backend architecture

```
Controller  ->  Service (interface + impl)  ->  Repository (Spring Data JPA)  ->  Oracle
   DTOs            business rules,                 entities
                   @Transactional
```

- **Controllers** only handle HTTP: params, status codes, OpenAPI annotations.
- **Services** hold business logic and transactions, and map entities to DTOs (entities never leave the service layer).
- **Repositories** handle persistence only.
- **`common/GlobalExceptionHandler`** returns errors as RFC 9457 `application/problem+json`, so every client parses them the same way.

```
Backend/src/main/java/Wasallny
├── WassalnyApplication.java
├── common/       # exceptions, global error handler
├── config/       # CORS (WebConfig), OpenAPI (OpenApiConfig)
└── transport/    # controller, service, repositories, entities, DTOs
```

## Running locally

Prerequisites: JDK 25, an Oracle database (e.g. `gvenzl/oracle-free` in Docker), Node + Angular CLI for the frontend.

```powershell
docker run -d --name oracle -p 1521:1521 -e ORACLE_PASSWORD=oracle gvenzl/oracle-free
```

```powershell
cd Backend; ./mvnw spring-boot:run
```

### Configuration (environment variables)

| Variable                  | Default                                        |
|---------------------------|------------------------------------------------|
| `SERVER_PORT`             | `8081`                                         |
| `DB_URL`                  | `jdbc:oracle:thin:@//localhost:1521/FREEPDB1`  |
| `DB_USERNAME` / `DB_PASSWORD` | `WASSALNY` / *(set your own — don't use the default outside dev)* |
| `APP_CORS_ALLOWED_ORIGIN` | `http://localhost:4200`                        |
| `APP_API_SERVER_URL`      | `http://localhost:8081` (shown in Swagger)     |
| `SPRINGDOC_ENABLED`       | `true` (set `false` in production)             |

## API documentation

With the backend running:

- Swagger UI: http://localhost:8081/swagger-ui.html
- OpenAPI JSON: http://localhost:8081/v3/api-docs/v1

The OpenAPI spec can generate typed clients for Angular (`openapi-generator` / `ng-openapi-gen`), Swift and Kotlin.

### Endpoints (v1)

| Method | Path                         | Description                              |
|--------|------------------------------|------------------------------------------|
| GET    | `/api/v1/health`             | Liveness check                           |
| GET    | `/api/v1/transport/modes`    | Active transport modes                   |
| GET    | `/api/v1/transport/routes?modeId=` | Active routes, optional mode filter (404 if mode unknown) |
| GET    | `/api/v1/transport/stops`    | Active stops with coordinates            |

## Frontend

```powershell
cd Frontend; npm install; npm start
```

Runs on http://localhost:4200 and calls the API on port 8081.
