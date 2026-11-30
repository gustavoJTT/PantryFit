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
- [Portuguese system vision](docs/pt-BR/VISAO.md)
- [English glossary](docs/en/GLOSSARY.md)
- [Portuguese glossary](docs/pt-BR/GLOSSARIO.md)
- [Portuguese project README](README.pt-BR.md)

## Current status

The project is in the early stages of development. The documentation, backend structure, business rules, and persistence layer are being organized progressively.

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

The same check runs automatically during `./mvnw verify` and in the CI
pipelines.

## License

The project license has not been defined yet.
