# Organization Management Backend

A Spring Boot application for managing organizers in a super admin dashboard.

## Features
- **Register Organizer**: Create new organizers with auto-generated codes.
- **Search**: Searchable dropdown support for organizations.
- **Soft Delete**: Organizers are soft-deleted to maintain data integrity.
- **Validation**: Input validation for all fields.

## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Maven

## Getting Started

1. Update database credentials in `src/main/resources/application.properties`.
2. Run `mvn spring-boot:run`.
3. Access APIs at `http://localhost:8080/api/organizers`.

## APIs
- `POST /api/organizers`: Create a new organizer.
- `GET /api/organizers/{id}`: Get organizer details.
- `GET /api/organizers/search`: Search organizers by name, email, or phone.
