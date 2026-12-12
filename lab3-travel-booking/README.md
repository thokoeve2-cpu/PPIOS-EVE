# Travel Booking System

A Java 17 application for managing travel destinations, transport, accommodation,
customers, bookings, reservations and payments.

## Technology
- Java 17
- Apache Maven
- JUnit 5
- JaCoCo

## Build
```bash
mvn clean compile
```

## Run tests
```bash
mvn clean test
```

## Coverage report
After tests run, open `target/site/jacoco/index.html` in a browser.

## Project packages
- `model` — domain entities and value objects
- `service` — business operations
- `repository` — data access
- `exception` — domain-specific exceptions
- `util` — shared utilities
- `cli` — command-line interface

## Assignment checklist
The domain model and README will be expanded in stages to document all classes,
fields, meaningful behaviours, associations and custom exceptions. Test coverage
will be measured and improved as the implementation grows.
