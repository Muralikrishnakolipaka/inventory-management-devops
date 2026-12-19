# Inventory Management API — DevOps Lab

A Java 21 / Spring Boot REST API for a small warehouse inventory system. Use it as the application source for your VirtualBox DevOps project.

## Features
- Create, list, view, update and delete products
- Search products by name
- Update stock quantity
- Find products at or below a low-stock threshold
- Request validation and consistent error responses
- Spring Boot Actuator health endpoint

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/products` | List products |
| GET | `/api/products/{id}` | Get product |
| POST | `/api/products` | Create product |
| PUT | `/api/products/{id}` | Update product |
| PATCH | `/api/products/{id}/stock` | Update stock |
| DELETE | `/api/products/{id}` | Delete product |
| GET | `/api/products/search?name=laptop` | Search by name |
| GET | `/api/products/low-stock?threshold=5` | Low stock |
| GET | `/actuator/health` | Health check |

POST example:
```json
{"name":"Laptop","sku":"LAP-100","price":65000.00,"quantity":8}
```

## Run locally
Requirements: Java 21, Maven 3.9+, PostgreSQL 16. Create database `inventory`, then configure `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` as environment variables.

```bash
mvn clean test
mvn spring-boot:run
```

The application listens on port 8080.

## Run with Docker Compose
Copy `.env.example` to `.env`, change the password, then run:

```bash
docker compose up -d --build
docker compose ps
docker compose logs -f app
curl http://localhost:8081/actuator/health
```

Stop with `docker compose down`. The PostgreSQL data is kept in a named volume. `docker compose down -v` deletes that data; avoid it unless you intend to reset the database.

## Jenkins / SonarQube assumptions
The Jenkinsfile expects a Maven tool named `Maven-3.9.12`, a SonarQube server configuration named `SonarQube-Server`, and a working SonarQube webhook to `/sonarqube-webhook/`. The SonarQube project key is `inventory-management`. Do not store tokens or passwords in Git.

## Nginx
`nginx/default.conf` is a sample host-level reverse proxy to the API on `127.0.0.1:8081`. Review and adapt it to your Nginx installation before enabling.

## Lab limitations
This is a learning starter, not a production-hardened service. It does not yet include authentication, authorization, pagination, database migrations, TLS, rate limiting, automated backups or a deployment stage in Jenkins. Add those as your own project tasks. `ddl-auto=update` is convenient for a lab; production systems should use Flyway or Liquibase.
# inventory-management-devops
