# PantryFit

> System for meal management, nutritional tracking, and pantry inventory management.

[![Java](https://img.shields.io/badge/Java-21%2B-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-green.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15%2B-blue.svg)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Enabled-blue.svg)](https://www.docker.com/)

PantryFit is a system designed to integrate pantry inventory management with meal tracking and nutritional analysis.

## Project purpose

The project connects the food available at home with what is consumed during the day. It is intended to support food registration, stock control, meal records, and nutritional monitoring in a single system.

PantryFit is also an academic and portfolio project focused on software engineering, Java, Spring Boot, PostgreSQL, layered architecture, Docker, and automated testing.

## Main features

- Food registration and categorization;
- Pantry stock control;
- Inventory entry, withdrawal, and adjustment records;
- Meal registration with ingredients and quantities;
- Calorie and macronutrient calculation;
- Automatic stock updates based on consumption;
- Historical records for meals and inventory movements.

## Technology stack

- Java 21+
- Spring Boot 4.1.1
- Maven
- PostgreSQL
- Docker and Docker Compose

## Documentation

- [Documentation index](docs/README.md)
- [System vision document](docs/en/VISION.md)
- [Layered architecture](docs/en/ARCHITECTURE.md)
- [Portuguese system vision](docs/pt-BR/VISAO.md)
- [Portuguese layered architecture](docs/pt-BR/ARQUITETURA.md)
- [English glossary](docs/en/GLOSSARY.md)
- [Portuguese glossary](docs/pt-BR/GLOSSARIO.md)
- [Portuguese project README](README.pt-BR.md)

## Available API

The API uses HTTP Basic: register an account and send its username and password
with each protected request. Passwords are stored with BCrypt. Each account can
access only its own pantry items.

- `POST /api/users/register` - creates an account;
- `POST /api/auth/login` and `GET /api/users/me` - return the authenticated account;
- `GET|POST /api/pantry-items` - lists or creates items;
- `GET|PUT|DELETE /api/pantry-items/{itemId}` - reads, updates, or deletes an item;
- `GET|POST /api/pantry-items/{itemId}/movements` - reads or creates stock movements.

Supported movement types are `ENTRY`, `WITHDRAWAL`, and `ADJUSTMENT`. For an
adjustment, `quantity` is the desired new balance; the history stores the
difference and the previous and final balances in the reason. `MEAL_CONSUMPTION`
is reserved for the meal workflow.

## UML class diagram

The domain diagram is described in PlantUML at
`docs/diagrams/domain-model.puml`. Generate the PNG and SVG files from the
command line with:

```bash
./scripts/generate-domain-class-diagram.sh
```

The build pipeline also generates both diagrams and publishes them as the
`domain-class-diagram` artifact of the GitHub Actions run.

![PantryFit domain class UML diagram](docs/diagrams/domain-model.png)

## Code smell detection

Run PMD from the command line to generate the HTML report at
`target/reports/pmd.html`:

```bash
./mvnw --batch-mode --no-transfer-progress pmd:pmd
```

The report uses best-practices, design, and performance rules. The pipeline
also runs the analysis and publishes its report as the `pmd-code-smells`
artifact. Findings alone do not fail the build. An intentional canary in
`src/test/java/br/com/pantryfit/PmdCodeSmellCanaryTest.java` lets the pipeline
confirm that the `ForLoopCanBeForeach` rule is detected.

## Getting started

Requirements:

- Java 21 or later;
- Maven or the Maven Wrapper;
- Docker and Docker Compose.

Run the application locally with:

```bash
./mvnw spring-boot:run
```

Check the Java coding style with the Google Java Style rules:

```bash
./mvnw checkstyle:check
```

Check for duplicated code with PMD CPD:

```bash
./mvnw pmd:cpd-check
```

Check application layer conformance with ArchUnit:

```bash
./mvnw --batch-mode --no-transfer-progress -Dtest=LayerArchitectureTest test
```

The same check runs automatically during `./mvnw verify` and in the CI
pipelines.

## License

The project license has not been defined yet.
