# User Management ServiceApp - Architecture Documentation

## Architecture Overview

The `user-management` ServiceApp follows a **hexagonal architecture** (also known as ports-and-adapters) pattern, which separates the core business logic from infrastructure concerns. This design ensures that the domain model remains independent of external frameworks, databases, and APIs, making the system more testable, maintainable, and adaptable to change.

The application is organized into five Maven modules that enforce clear boundaries:

- **Domain Module**: Contains pure business logic—entities, value objects, and port interfaces. This module has no dependencies on frameworks or infrastructure.
- **Application Module**: Implements use cases and orchestrates domain operations. It depends only on the domain module and defines DTOs for external communication.
- **Infrastructure Adapters**: Two separate modules handle external concerns—REST adapters for HTTP APIs and persistence adapters for database operations. These implement the ports defined in the domain.
- **Boot Module**: Wires everything together with Spring Boot configuration, dependency injection, and application startup.

This structure allows the domain and application layers to evolve independently of infrastructure choices. For example, you could swap JPA for MongoDB or add a GraphQL adapter without touching the core business logic.

## Module Structure

```
user-management/
├── pom.xml (parent)
├── user-management-domain/
│   └── src/main/java/com/pennriver/serviceapps/usermanagement/
│       └── domain/
│           ├── model/
│           │   ├── User.java
│           │   ├── Role.java
│           │   ├── UserId.java
│           │   ├── EmailAddress.java
│           │   └── UserStatus.java
│           └── port/
│               ├── UserRepository.java
│               ├── RoleRepository.java
│               └── UserQueryService.java
├── user-management-application/
│   └── src/main/java/com/pennriver/serviceapps/usermanagement/
│       └── application/
│           ├── dto/
│           │   ├── CreateUserRequest.java
│           │   ├── UpdateUserRequest.java
│           │   └── UserResponse.java
│           ├── service/
│           │   ├── CreateUserService.java
│           │   ├── GetUserService.java
│           │   ├── ListUsersService.java
│           │   ├── UpdateUserService.java
│           │   ├── DeactivateUserService.java
│           │   ├── AssignRoleToUserService.java
│           │   └── RemoveRoleFromUserService.java
│           └── mapper/
│               └── UserMapper.java
├── user-management-adapters-rest/
│   └── src/main/java/com/pennriver/serviceapps/usermanagement/
│       └── adapters/
│           └── rest/
│               └── controller/
│                   └── UserController.java
├── user-management-adapters-persistence/
│   └── src/main/java/com/pennriver/serviceapps/usermanagement/
│       └── adapters/
│           └── persistence/
│               ├── entity/
│               │   ├── UserEntity.java
│               │   └── UserStatusEntity.java
│               ├── repository/
│               │   └── JpaUserRepository.java
│               ├── adapter/
│               │   ├── UserRepositoryAdapter.java
│               │   ├── UserQueryServiceAdapter.java
│               │   └── RoleRepositoryAdapter.java
│               └── mapper/
│                   └── UserEntityMapper.java
└── user-management-boot/
    └── src/main/
        ├── java/com/pennriver/serviceapps/usermanagement/
        │   ├── UserManagementApplication.java
        │   ├── config/
        │   │   └── ApplicationConfig.java
        │   └── controller/
        │       └── HealthController.java
        └── resources/
            └── application.yml
```

## Module Details

### user-management-domain

**Purpose**: Contains the core business logic with no external dependencies. This is the heart of the application where business rules and domain concepts live.

**Key Packages**:
- `domain.model`: Domain entities (`User`, `Role`) and value objects (`UserId`, `EmailAddress`, `UserStatus`). These are immutable and enforce business invariants.
- `domain.port`: Interfaces that define contracts for external operations (repositories, query services). These are implemented by adapters in the infrastructure layer.

**Core Classes**:
- `User`: Main domain entity representing a user with name, email, status, roles, and metadata.
- `Role`: Domain entity representing a role with permissions.
- `UserId`: Value object wrapping a UUID for type safety.
- `EmailAddress`: Value object with built-in validation.
- `UserStatus`: Enumeration for user account states.
- `UserRepository`: Port interface for persisting and retrieving users.
- `RoleRepository`: Port interface for retrieving roles.
- `UserQueryService`: Port interface for querying users with filters.

### user-management-application

**Purpose**: Implements use cases that orchestrate domain operations. This layer translates between external requests (DTOs) and domain models.

**Key Packages**:
- `application.dto`: Request and response DTOs for API communication. These are separate from domain models to allow API evolution without affecting the domain.
- `application.service`: Use case services (e.g., `CreateUserService`, `UpdateUserService`) that implement business workflows.
- `application.mapper`: Mappers that convert between domain entities and DTOs.

**Core Classes**:
- `CreateUserRequest`, `UpdateUserRequest`, `UserResponse`: DTOs for API communication.
- `CreateUserService`: Creates a new user with validation.
- `GetUserService`: Retrieves a user by ID.
- `ListUsersService`: Lists users with optional filters.
- `UpdateUserService`: Updates user information.
- `DeactivateUserService`: Deactivates a user account.
- `AssignRoleToUserService`: Assigns a role to a user.
- `RemoveRoleFromUserService`: Removes a role from a user.
- `UserMapper`: Converts between `User` domain entities and `UserResponse` DTOs.

### user-management-adapters-rest

**Purpose**: Provides REST API endpoints using Spring MVC. This adapter translates HTTP requests into application service calls.

**Key Packages**:
- `adapters.rest.controller`: REST controllers that handle HTTP requests and responses.

**Core Classes**:
- `UserController`: REST controller exposing endpoints for user CRUD operations and role management.

**Endpoints**:
- `POST /api/v1/users`: Create a new user
- `GET /api/v1/users/{id}`: Get user by ID
- `GET /api/v1/users`: List users (with optional filters: email, status, roleId)
- `PUT /api/v1/users/{id}`: Update user
- `DELETE /api/v1/users/{id}`: Deactivate user
- `POST /api/v1/users/{id}/roles/{roleId}`: Assign role to user
- `DELETE /api/v1/users/{id}/roles/{roleId}`: Remove role from user

### user-management-adapters-persistence

**Purpose**: Implements persistence using JPA and PostgreSQL. This adapter translates between domain models and database entities.

**Key Packages**:
- `adapters.persistence.entity`: JPA entities (`UserEntity`) that map to database tables.
- `adapters.persistence.repository`: Spring Data JPA repositories.
- `adapters.persistence.adapter`: Adapters that implement domain ports (e.g., `UserRepositoryAdapter`).
- `adapters.persistence.mapper`: Mappers between domain entities and JPA entities.

**Core Classes**:
- `UserEntity`: JPA entity representing a user in the database.
- `JpaUserRepository`: Spring Data JPA repository interface.
- `UserRepositoryAdapter`: Implements `UserRepository` port using JPA.
- `UserQueryServiceAdapter`: Implements `UserQueryService` port using JPA.
- `RoleRepositoryAdapter`: Implements `RoleRepository` port (currently in-memory, can be extended to JPA).
- `UserEntityMapper`: Converts between `User` domain entities and `UserEntity` JPA entities.

### user-management-boot

**Purpose**: Bootstrap module that wires all components together using Spring Boot. Contains the main application class, configuration, and health endpoints.

**Key Packages**:
- Root package: Main application class and configuration.
- `config`: Spring configuration classes for dependency injection.
- `controller`: Health and info endpoints.

**Core Classes**:
- `UserManagementApplication`: Main Spring Boot application class with `@SpringBootApplication`.
- `ApplicationConfig`: Configuration class that creates and wires application services.
- `HealthController`: Provides `/api/v1/health` and `/api/v1/info` endpoints.

**Configuration**:
- `application.yml`: Spring Boot configuration including database connection, JPA settings, and logging.

## Framework-Specific Notes

### Spring Boot Integration

The architecture maps cleanly onto Spring Boot conventions:

1. **Dependency Injection**: Port implementations (adapters) are annotated with `@Component` or `@Repository`, making them available for injection. Application services are created as `@Bean` methods in `ApplicationConfig`.

2. **Component Scanning**: The main application class uses `@SpringBootApplication` with `scanBasePackages` to ensure all adapters and controllers are discovered.

3. **JPA Configuration**: `@EnableJpaRepositories` and `@EntityScan` are used to configure JPA repositories and entity scanning separately from domain models.

4. **REST Controllers**: Controllers use standard Spring MVC annotations (`@RestController`, `@RequestMapping`, `@GetMapping`, etc.) and leverage `@Valid` for request validation.

5. **Configuration**: Application properties are externalized in `application.yml`, following Spring Boot's convention-over-configuration approach.

### Startup and Wiring

The application follows this initialization flow:

1. Spring Boot starts and scans for components.
2. JPA repositories and entities are initialized.
3. Adapters (implementing ports) are instantiated as Spring beans.
4. Application services are created via `ApplicationConfig` and injected with port implementations.
5. REST controllers are instantiated and injected with application services.
6. The application is ready to serve requests.

This ensures that dependencies flow inward: infrastructure → application → domain, maintaining the hexagonal architecture boundaries.

## Core Classes Summary

### Domain Layer
- `User`, `Role`: Domain entities
- `UserId`, `EmailAddress`: Value objects
- `UserStatus`: Enumeration
- `UserRepository`, `RoleRepository`, `UserQueryService`: Port interfaces

### Application Layer
- `CreateUserService`, `UpdateUserService`, `DeactivateUserService`: User lifecycle use cases
- `GetUserService`, `ListUsersService`: Query use cases
- `AssignRoleToUserService`, `RemoveRoleFromUserService`: Role management use cases
- `CreateUserRequest`, `UpdateUserRequest`, `UserResponse`: DTOs
- `UserMapper`: DTO mapper

### Infrastructure Layer
- `UserController`: REST API controller
- `UserEntity`: JPA entity
- `UserRepositoryAdapter`, `UserQueryServiceAdapter`, `RoleRepositoryAdapter`: Port implementations
- `UserEntityMapper`: Entity mapper

### Boot Layer
- `UserManagementApplication`: Main class
- `ApplicationConfig`: Dependency wiring
- `HealthController`: Health endpoints

## Future Module Suggestions

To keep the architecture extensible, consider these future modules:

1. **user-management-events**: Event publishing module for domain events (e.g., `UserCreated`, `RoleAssigned`). This would integrate with a messaging bus (SNS/SQS/EventBridge/Kafka) and allow other ServiceApps to react to user management changes.

2. **user-management-admin-ui-api**: A separate BFF (Backend-for-Frontend) module tailored for admin UI needs. This could provide GraphQL endpoints, specialized queries, and UI-specific aggregations.

3. **user-management-integration**: Module for external integrations (e.g., SSO/IdP synchronization, email service integration, audit logging to external systems).

4. **user-management-testing**: Shared test utilities, fixtures, and builders for use across modules.

5. **user-management-api-contract**: OpenAPI/Swagger specification module that defines the external API contract independently of implementation.

These modules can be added incrementally without disrupting the existing architecture, as they would implement additional ports or extend existing adapters.





