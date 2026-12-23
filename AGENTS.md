# Project: Infoken Book Rent Management System
Stack: Java 25, Spring Boot 4.1.4, Maven, Thymeleaf, Bootstrap,
PostgreSQL, Flyway, Spring Security, Spring Data JPA, JUnit.
Base package: com.infoken.book_rent

Rules
- Layers: Controller -> Service -> Repository. No business logic in controllers.
- Tests are in tests/java (set in pom.xml). Never create src/test.
- Schema changes only through new Flyway files. Never edit a merged one.
- Money uses BigDecimal. Validate all input. Use DTOs, never expose entities.
- Never hardcode secrets. Read them from environment variables.
- Keep CSRF on. Use th:text, never th:utext for user data.
- Every feature needs unit tests and API tests, including forbidden access.
- Never delete or weaken a test to make the build pass.
- Change only what the task needs. Ask when a requirement is unclear.
- Do not commit or push. The developer does that.
- Finish by running mvnw.cmd clean verify and explaining the changes simply.
