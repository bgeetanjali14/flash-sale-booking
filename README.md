# Flash Sale Booking System (Stage 2)

Spring Boot, Spring Security, PostgreSQL. Each seat is sold only once.

## Run
1. Put your PostgreSQL password in `src/main/resources/local.properties`.
2. Run the tests (they use an in-memory database).
3. Run `FlashSaleApplication` and open http://localhost:8080

## Security
- Passwords are stored as BCrypt hashes.
- HTTP Basic login. It needs HTTPS if ever put online.
- Any logged-in user can create events (admin role not built yet).

## Not built yet
Admin role, temporary seat holds (Redis), payments, Kafka, Docker, load testing.
