# Lending Application (Case Study)

Simple Spring Boot lending demo using module-based design (`customerProfile`, `product`, `loanManagement`, `notification`) with JWT authentication, Swagger OpenAPI 3 docs, and H2 embedded database.

## Tech Stack
- Java 25
- Spring Boot 4.1
- Spring Web MVC, Data JPA, Security
- H2 embedded database
- JWT (`jjwt`)
- Swagger/OpenAPI (`springdoc`)

## Features Implemented
- Authentication module (`/api/auth/login`) returning JWT token
- Product module with tenure + fee configuration
- Loan management module (create loan, repayment, states, customer loan listing)
- Overdue sweep job (scheduled) applying late fee + daily fee and sending notification events
- Customer profile module (CRUD + loan limit)
- Notification module (event records + customer notification listing)
- Seed data script for demo scenarios

## Project Structure
- `src/main/java/com/lending/application/modules/customerProfile`
- `src/main/java/com/lending/application/modules/product`
- `src/main/java/com/lending/application/modules/loanManagement`
- `src/main/java/com/lending/application/modules/notification`
- `src/main/java/com/lending/application/modules/auth`
- `src/main/java/com/lending/application/security`

## Run
```bash
cd application
./mvnw spring-boot:run
```

## Test
```bash
cd application
./mvnw test
```

## API Docs
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- H2 Console: `http://localhost:8080/h2-console`

## Default Seed Users
Loaded from `src/main/resources/data.sql`:
- `john / password`
- `jane / password`

## Quick API Flow
1) Login and get token
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"userName":"john","password":"password"}'
```

2) Call secured endpoint with bearer token
```bash
curl http://localhost:8080/api/products \
  -H 'Authorization: Bearer <TOKEN>'
```

## Seed + Schema Scripts
- Seed script (auto-executed): `src/main/resources/data.sql`
- Schema reference script (manual): `schema.sql`

## Notes
- Database schema is auto-created by JPA (`spring.jpa.hibernate.ddl-auto=update`).

