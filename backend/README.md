# Amazon Like Backend

Spring Boot REST API for the Amazon-like e-commerce application.

## Features

- JWT Authentication (Login/Signup)
- 4 Main Entities: User, Product, Cart, Order
- Swagger/OpenAPI Documentation
- Global and Local Exception Handling
- Log4j2 Logging
- Service Layer with Interfaces and Implementations

## Setup

1. Ensure Java 17+ is installed
2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The API will be available at http://localhost:8080

## API Documentation

Once the application is running, access Swagger UI at:
http://localhost:8080/swagger-ui.html

## Database

The application uses H2 in-memory database by default. Access the H2 console at:
http://localhost:8080/h2-console

- JDBC URL: jdbc:h2:mem:amazonlike
- Username: sa
- Password: (empty)

## JWT Configuration

JWT secret and expiration are configured in `application.yml`. For production, use a secure secret key.

## Logging

Logs are written to:
- Console
- `logs/application.log` file

Log4j2 configuration is in `src/main/resources/log4j2.xml`
