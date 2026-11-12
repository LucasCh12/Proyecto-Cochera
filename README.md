# Proyecto Cochera

Sistema de gestión de cochera (pisos, slots, vehículos, tickets y usuarios) que expondré en 3 etapas evolutivas para mostrar el paso de Java SE a Spring Boot con API REST.

## Roadmap

### Fase 1: MVC consola puro (Java SE) — ✅ completada
- Separación de responsabilidades (Model / View / Controller)
- POO
- Colecciones
- Testing con JUnit 5 + EasyMock

### Fase 2: Spring Boot + Base de datos — 🚧 en progreso
- JPA / Hibernate
- Repositorios
- Transacciones
- Migraciones con Flyway o Liquibase

### Fase 3: API REST + Front simple — ⏳ pendiente
- Controllers REST
- DTOs
- Validación
- Manejo de errores con `@ControllerAdvice`
- Front simple con HTML + JS

## Estructura del repositorio
- `console-app`: Fase 1 (MVC consola)
- `spring-boot-db`: Fase 2
- `api-rest`: Fase 3
- `main`: versión más reciente estable

## Cómo ejecutar (Fase 1)
```bash
./mvnw clean test
./mvnw spring-boot:run
