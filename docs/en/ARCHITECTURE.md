# PantryFit Layered Architecture

This document describes PantryFit's application layers, Java packages, repository folders, classes, and allowed dependencies across packages and folders. Architectural conformance is automatically verified using **ArchUnit** (`archunit-junit6`) from the command line and in the CI pipeline.

## 1. Layer Overview

The backend follows a domain-oriented layered architecture under the root package `br.com.pantryfit`:

1. **Application / Bootstrap (`Application`)**: Spring Boot entry point and bootstrap wiring.
2. **Configuration (`Config`)**: infrastructure configuration (Flyway migrations, HTTP security, JSON authentication entry point).
3. **Presentation / Web (`Controller`)**: REST endpoints and global HTTP exception handling (`@RestController` and `@RestControllerAdvice`).
4. **Security (`Security`)**: Spring Security authentication adapter (`UserDetailsService`).
5. **Application / Business (`Service`)**: business rules, transactions, and orchestration between repositories and DTOs.
6. **Persistence (`Repository`)**: Spring Data JPA interfaces for PostgreSQL data access.
7. **Entities (`Entity`)**: JPA entities mapped to relational database tables.
8. **Shared Domain (`Domain`)**: domain enums and value types independent of persistence and transport.
9. **Data Transfer Objects (`DTO`)**: immutable `record` contracts for API requests, responses, and errors.
10. **Exceptions (`Exception`)**: business exceptions with no dependency on Web layers or DTOs.

## 2. Layers, Packages, Folders, and Classes

| Layer | Java Package | Repository Folder | Classes / Interfaces / Records / Enums |
| :--- | :--- | :--- | :--- |
| **Application** | `br.com.pantryfit` | `src/main/java/br/com/pantryfit/` | `PantryFitApplication` |
| **Config** | `br.com.pantryfit.config` | `src/main/java/br/com/pantryfit/config/` | `DatabaseMigrationConfig`, `JsonAuthenticationEntryPoint`, `SecurityConfig` |
| **Controller** | `br.com.pantryfit.controller` | `src/main/java/br/com/pantryfit/controller/` | `GlobalExceptionHandler`, `PantryItemController`, `StockMovementController`, `UserController` |
| **Security** | `br.com.pantryfit.security` | `src/main/java/br/com/pantryfit/security/` | `PantryFitUserDetailsService` |
| **Service** | `br.com.pantryfit.service` | `src/main/java/br/com/pantryfit/service/` | `PantryItemService`, `StockMovementService`, `UserService` |
| **Repository** | `br.com.pantryfit.repository` | `src/main/java/br/com/pantryfit/repository/` | `MealItemRepository`, `PantryItemRepository`, `StockMovementRepository`, `UserRepository` |
| **Entity** | `br.com.pantryfit.entity` | `src/main/java/br/com/pantryfit/entity/` | `Meal`, `MealItem`, `NutritionalInfo`, `PantryItem`, `StockMovement`, `User` |
| **Domain** | `br.com.pantryfit.domain` | `src/main/java/br/com/pantryfit/domain/` | `MeasurementUnit`, `StockMovementType` |
| **DTO** | `br.com.pantryfit.dto` | `src/main/java/br/com/pantryfit/dto/` | `ApiError`, `PantryItemRequest`, `PantryItemResponse`, `StockMovementRequest`, `StockMovementResponse`, `UserRequest`, `UserResponse` |
| **Exception** | `br.com.pantryfit.exception` | `src/main/java/br/com/pantryfit/exception/` | `BadRequestException`, `ConflictException`, `ResourceNotFoundException` |

### Resource and Test Folders

| Purpose | Package / Path | Files |
| :--- | :--- | :--- |
| **Resources and migrations** | `src/main/resources/` | `application.properties`, `application-test.properties`, `db/migration/V1__create_initial_schema.sql` |
| **Context and canary tests** | `src/test/java/br/com/pantryfit/` | `PantryFitApplicationTests`, `PmdCodeSmellCanaryTest` |
| **Service unit tests** | `src/test/java/br/com/pantryfit/service/` | `StockMovementServiceTests`, `UserServiceTests` |
| **Layer conformance tests** | `src/test/java/br/com/pantryfit/architecture/` | `LayerArchitectureTest` |

## 3. Package and Folder Dependencies

The dependency graph between packages and folders is strictly acyclic (DAG), flowing downward from upper layers to lower layers:

```mermaid
flowchart TD
    App["br.com.pantryfit (Application)"] --> Config["br.com.pantryfit.config"]
    Config --> DTO["br.com.pantryfit.dto"]
    Controller["br.com.pantryfit.controller"] --> Service["br.com.pantryfit.service"]
    Controller --> DTO
    Controller --> Exception["br.com.pantryfit.exception"]
    Security["br.com.pantryfit.security"] --> Service
    Security --> Exception
    Security --> Entity["br.com.pantryfit.entity"]
    Service --> Repository["br.com.pantryfit.repository"]
    Service --> Entity
    Service --> Domain["br.com.pantryfit.domain"]
    Service --> DTO
    Service --> Exception
    Repository --> Entity
    Entity --> Domain
    DTO --> Domain
```

### Allowed Dependency Matrix

| Source Package / Folder | Allowed Target Packages / Folders | Key Constraints |
| :--- | :--- | :--- |
| `br.com.pantryfit` (`src/main/java/br/com/pantryfit`) | `config` | Bootstrap only; may not be accessed by any layer. |
| `config` (`.../config`) | `dto` | Accessed only by `Application`; does not access `service`, `repository`, or `entity`. |
| `controller` (`.../controller`) | `service`, `dto`, `exception` | HTTP entry point; must not access `repository` or `entity` directly. |
| `security` (`.../security`) | `service`, `exception`, `entity` | Must not access `repository` directly (delegates to `UserService`). |
| `service` (`.../service`) | `repository`, `entity`, `domain`, `dto`, `exception` | Accessed only by `controller` and `security`; does not access `controller` or `config`. |
| `repository` (`.../repository`) | `entity` | Accessed exclusively by `service`. |
| `entity` (`.../entity`) | `domain` | Does not access upper layers; never accessed by `controller` or `dto`. |
| `dto` (`.../dto`) | `domain` | API contracts; does not depend on `entity`, `repository`, or `service`. |
| `exception` (`.../exception`) | — | Pure business exceptions; must not depend on `dto`, `controller`, `jakarta.servlet`, or `org.springframework.web`. |
| `domain` (`.../domain`) | — | Shared enums with no internal dependencies. |

## 4. Automated Conformance Verification

The rules above are enforced in `src/test/java/br/com/pantryfit/architecture/LayerArchitectureTest.java` using `com.tngtech.archunit:archunit-junit6`:

- **Layered architecture (`LAYERED_ARCHITECTURE_IS_RESPECTED`)**: enforces allowed accesses across all 10 layers.
- **Presentation isolation (`CONTROLLERS_DO_NOT_ACCESS_PERSISTENCE`)**: prevents `controller` from depending on `repository` or `entity`.
- **DTO decoupling (`DTOS_DO_NOT_DEPEND_ON_ENTITIES`)**: prevents `dto` from depending on `entity`.
- **Exception purity (`EXCEPTIONS_DO_NOT_DEPEND_ON_DTO_OR_WEB`)**: prevents `exception` from depending on `dto`, `controller`, `jakarta.servlet`, or `org.springframework.web`.
- **Service-mediated security (`SECURITY_DOES_NOT_ACCESS_REPOSITORIES`)**: prevents `security` from accessing `repository` directly.
- **Acyclic packages (`PACKAGES_ARE_FREE_OF_CYCLES`)**: ensures subpackages of `br.com.pantryfit` have no dependency cycles.

Run from the command line with:

```bash
./mvnw --batch-mode --no-transfer-progress -Dtest=LayerArchitectureTest test
```
