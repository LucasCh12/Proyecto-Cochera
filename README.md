# Cochera Project

A parking lot management system (floors, slots, vehicles, tickets, and users) that I will showcase in 3 evolutionary stages to demonstrate the transition from Java SE to Spring Boot with a REST API.

## Roadmap

### Phase 1: Pure console MVC (Java SE) — 🚧 in progress
- Separation of concerns (Model / View / Controller)
- OOP
- Collections
- Testing with JUnit 5 + EasyMock

### Phase 2: Spring Boot + Database — ⏳ pending
- JPA / Hibernate
- Repositories
- Transactions
- Migrations with Flyway or Liquibase

### Phase 3: REST API + Simple Frontend — ⏳ pending
- REST Controllers
- DTOs
- Validation
- Error handling with `@ControllerAdvice`
- Simple frontend with HTML + JS

## Repository structure
- `console-app`: Phase 1 (console MVC)
- `spring-boot-db`: Phase 2
- `api-rest`: Phase 3
- `main`: latest stable version

## How to run (Phase 1)
```bash
./mvnw clean test
./mvnw spring-boot:run
