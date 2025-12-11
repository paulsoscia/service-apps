# User Management ServiceApp

A hexagonal architecture microservice for managing users and roles in the Penn River policy administration platform.

## Overview

This ServiceApp provides REST APIs for:
- Basic CRUD operations for users
- Role assignment and removal
- User search and querying (by email, status, role)

## Architecture

This ServiceApp follows a **hexagonal architecture** (ports-and-adapters) pattern with clear separation between:
- **Domain**: Core business logic (entities, value objects, ports)
- **Application**: Use cases and DTOs
- **Infrastructure**: REST adapters and persistence adapters
- **Boot**: Spring Boot configuration and wiring

See [ARCHITECTURE.md](./ARCHITECTURE.md) for detailed documentation.

## Technology Stack

- **Java**: 21
- **Framework**: Spring Boot 3.2.0
- **Build Tool**: Maven (multi-module)
- **Database**: PostgreSQL (via JPA/Hibernate)
- **Runtime**: Cloud-native, containerized, targeting Kubernetes

## Project Structure

```
user-management/
├── user-management-domain/          # Core domain logic
├── user-management-application/     # Use cases and DTOs
├── user-management-adapters-rest/   # REST API controllers
├── user-management-adapters-persistence/  # JPA persistence
└── user-management-boot/            # Spring Boot application
```

## Building and Running

### Prerequisites

- Java 21
- Maven 3.8+
- PostgreSQL 12+ (or Docker)

### Build

```bash
mvn clean install
```

### Run

1. Start PostgreSQL using Docker Compose:
   ```bash
   docker-compose up -d
   ```
   
   This will start a PostgreSQL 16 container with:
   - Database: `user_management`
   - Username: `postgres`
   - Password: `postgres`
   - Port: `5432`
   
   To stop the database:
   ```bash
   docker-compose down
   ```
   
   To stop and remove volumes (clean slate):
   ```bash
   docker-compose down -v
   ```

2. Update `application.yml` with your database credentials if needed (defaults match docker-compose.yml).

3. Run the application:
   ```bash
   cd user-management-boot
   mvn spring-boot:run
   ```

   Or run from the parent directory:
   ```bash
   mvn spring-boot:run -pl user-management-boot
   ```

The application will start on `http://localhost:8080`.

## API Endpoints

### Health and Info
- `GET /api/v1/health` - Health check
- `GET /api/v1/info` - Service information

### Users
- `POST /api/v1/users` - Create a new user
- `GET /api/v1/users/{id}` - Get user by ID
- `GET /api/v1/users` - List users (optional filters: `email`, `status`, `roleId`)
- `PUT /api/v1/users/{id}` - Update user
- `DELETE /api/v1/users/{id}` - Deactivate user

### Role Management
- `POST /api/v1/users/{id}/roles/{roleId}` - Assign role to user
- `DELETE /api/v1/users/{id}/roles/{roleId}` - Remove role from user

## Example Requests

### Create User
```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "metadata": {"department": "Engineering"}
  }'
```

### Get User
```bash
curl http://localhost:8080/api/v1/users/{userId}
```

### List Users
```bash
curl "http://localhost:8080/api/v1/users?status=ACTIVE&roleId=admin"
```

### Assign Role
```bash
curl -X POST http://localhost:8080/api/v1/users/{userId}/roles/admin
```

## Configuration

Configuration is managed via `application.yml` in the boot module. Key settings:

- Database connection (PostgreSQL)
- JPA/Hibernate settings
- Server port (default: 8080)
- Logging levels

Environment variables can override settings:
- `DB_USERNAME`: Database username
- `DB_PASSWORD`: Database password

## Development

### Module Dependencies

Dependencies flow inward following hexagonal architecture:
- **Boot** → depends on all modules
- **REST Adapters** → depends on Application
- **Persistence Adapters** → depends on Domain
- **Application** → depends on Domain
- **Domain** → no dependencies

### Adding New Features

1. **Domain Changes**: Add entities/value objects/ports in `user-management-domain`
2. **Use Cases**: Implement services in `user-management-application`
3. **API**: Add controllers in `user-management-adapters-rest`
4. **Persistence**: Extend adapters in `user-management-adapters-persistence`

See [ARCHITECTURE.md](./ARCHITECTURE.md) for detailed guidance.

## Testing

```bash
mvn test
```

## Future Enhancements

See [ARCHITECTURE.md](./ARCHITECTURE.md) for suggestions on future modules:
- Event publishing (`user-management-events`)
- Admin UI API (`user-management-admin-ui-api`)
- External integrations (`user-management-integration`)

## License

Copyright © Penn River. All rights reserved.





