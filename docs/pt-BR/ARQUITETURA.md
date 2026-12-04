# Arquitetura em Camadas do PantryFit

Este documento descreve as camadas da aplicação PantryFit, seus pacotes Java, pastas no repositório, classes e as dependências permitidas entre camadas, pacotes e pastas. A conformidade arquitetural é verificada automaticamente via **ArchUnit** (`archunit-junit6`) em linha de comando e no pipeline de CI.

## 1. Visão geral das camadas

O backend segue uma arquitetura em camadas orientada ao domínio, organizada sob o pacote raiz `br.com.pantryfit`:

1. **Aplicação / Bootstrap (`Application`)**: ponto de entrada do Spring Boot e inicialização da aplicação.
2. **Configuração (`Config`)**: configuração de infraestrutura (migrações Flyway, segurança HTTP e ponto de entrada de autenticação JSON).
3. **Apresentação / Web (`Controller`)**: endpoints REST e tratamento global de exceções HTTP (`@RestController` e `@RestControllerAdvice`).
4. **Segurança (`Security`)**: adaptação de autenticação do Spring Security (`UserDetailsService`).
5. **Aplicação / Negócio (`Service`)**: regras de negócio, transações e orquestração entre repositórios e DTOs.
6. **Persistência (`Repository`)**: interfaces Spring Data JPA para acesso ao banco de dados PostgreSQL.
7. **Entidades (`Entity`)**: entidades JPA mapeadas para as tabelas relacionais.
8. **Domínio compartilhado (`Domain`)**: tipos e enumerações de domínio independentes de persistência e de transporte.
9. **Transferência de Dados (`DTO`)**: contratos imutáveis (`record`) de entrada, saída e erro da API.
10. **Exceções (`Exception`)**: exceções de negócio sem dependência de camada Web ou DTOs.

## 2. Mapeamento de camadas, pacotes, pastas e classes

| Camada | Pacote Java | Pasta no repositório | Classes / Interfaces / Records / Enums |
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

### Pastas de recursos e testes

| Finalidade | Pacote / Caminho | Arquivos |
| :--- | :--- | :--- |
| **Recursos e migrações** | `src/main/resources/` | `application.properties`, `application-test.properties`, `db/migration/V1__create_initial_schema.sql` |
| **Testes de contexto e canário** | `src/test/java/br/com/pantryfit/` | `PantryFitApplicationTests`, `PmdCodeSmellCanaryTest` |
| **Testes de serviços** | `src/test/java/br/com/pantryfit/service/` | `StockMovementServiceTests`, `UserServiceTests` |
| **Testes de conformidade de camadas** | `src/test/java/br/com/pantryfit/architecture/` | `LayerArchitectureTest` |

## 3. Dependências entre pacotes e pastas

O grafo de dependências entre pacotes e pastas é acíclico (DAG) e segue a direção das camadas superiores para as inferiores:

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

### Matriz de dependências permitidas

| Pacote / Pasta de origem | Depende de (pacotes / pastas de destino) | Restrições principais |
| :--- | :--- | :--- |
| `br.com.pantryfit` (`src/main/java/br/com/pantryfit`) | `config` | Apenas inicialização; não pode ser acessado por nenhuma camada. |
| `config` (`.../config`) | `dto` | Acessado apenas pela camada `Application`; não acessa `service`, `repository` ou `entity`. |
| `controller` (`.../controller`) | `service`, `dto`, `exception` | Ponto de entrada HTTP; não pode acessar `repository` nem `entity` diretamente. |
| `security` (`.../security`) | `service`, `exception`, `entity` | Não pode acessar `repository` diretamente (deve delegar ao `UserService`). |
| `service` (`.../service`) | `repository`, `entity`, `domain`, `dto`, `exception` | Acessado apenas por `controller` e `security`; não acessa `controller` nem `config`. |
| `repository` (`.../repository`) | `entity` | Acessado exclusivamente por `service`. |
| `entity` (`.../entity`) | `domain` | Não acessa camadas superiores; nunca acessado por `controller` ou `dto`. |
| `dto` (`.../dto`) | `domain` | Contratos de API; não depende de `entity`, `repository` ou `service`. |
| `exception` (`.../exception`) | — | Exceções puras de domínio/negócio; não depende de `dto`, `controller` ou APIs Web (`jakarta.servlet`, `org.springframework.web`). |
| `domain` (`.../domain`) | — | Enumerações compartilhadas sem dependências internas. |

## 4. Verificação automatizada de conformidade

As regras acima são validadas em `src/test/java/br/com/pantryfit/architecture/LayerArchitectureTest.java` usando `com.tngtech.archunit:archunit-junit6`:

- **Arquitetura em camadas (`LAYERED_ARCHITECTURE_IS_RESPECTED`)**: garante os acessos permitidos entre todas as 10 camadas.
- **Isolamento da apresentação (`CONTROLLERS_DO_NOT_ACCESS_PERSISTENCE`)**: impede que `controller` dependa de `repository` ou `entity`.
- **Desacoplamento de DTOs (`DTOS_DO_NOT_DEPEND_ON_ENTITIES`)**: impede que `dto` dependa de `entity`.
- **Pureza das exceções (`EXCEPTIONS_DO_NOT_DEPEND_ON_DTO_OR_WEB`)**: impede que `exception` dependa de `dto`, `controller`, `jakarta.servlet` ou `org.springframework.web`.
- **Respeito à camada de serviço na segurança (`SECURITY_DOES_NOT_ACCESS_REPOSITORIES`)**: impede que `security` acesse `repository` diretamente.
- **Ausência de ciclos (`PACKAGES_ARE_FREE_OF_CYCLES`)**: garante que os subpacotes de `br.com.pantryfit` sejam livres de dependências cíclicas.

Execute pela linha de comando com:

```bash
./mvnw --batch-mode --no-transfer-progress -Dtest=LayerArchitectureTest test
```
