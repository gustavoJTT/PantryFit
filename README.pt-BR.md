# PantryFit

> Sistema para gestão de refeições, controle nutricional e gerenciamento de estoque do pantry.

[![Java](https://img.shields.io/badge/Java-21%2B-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-green.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15%2B-blue.svg)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Enabled-blue.svg)](https://www.docker.com/)

O PantryFit é um sistema desenvolvido para integrar o gerenciamento do estoque do pantry com o registro de refeições e a análise nutricional.

## Objetivo do projeto

O projeto conecta os alimentos disponíveis em casa ao que é consumido ao longo do dia. A proposta é apoiar o cadastro de alimentos, o controle de estoque, o registro de refeições e o acompanhamento nutricional em um único sistema.

O PantryFit também é um projeto acadêmico e de portfólio, com foco em engenharia de software, Java, Spring Boot, PostgreSQL, arquitetura em camadas, Docker e testes automatizados.

## Principais funcionalidades

- Cadastro e categorização de alimentos;
- Controle do estoque do pantry;
- Registro de entradas, saídas e ajustes de inventário;
- Registro de refeições com ingredientes e quantidades;
- Cálculo de calorias e macronutrientes;
- Atualização automática do estoque com base no consumo;
- Histórico de refeições e movimentações do estoque.

## Tecnologias

- Java 21 ou superior;
- Spring Boot 4.1.1;
- Maven;
- PostgreSQL;
- Docker e Docker Compose.

## Documentação

- [Índice da documentação](docs/README.md)
- [Documento de visão do sistema](docs/pt-BR/VISAO.md)
- [Arquitetura em camadas](docs/pt-BR/ARQUITETURA.md)
- [System vision document](docs/en/VISION.md)
- [Layered architecture](docs/en/ARCHITECTURE.md)
- [Glossário em português](docs/pt-BR/GLOSSARIO.md)
- [Glossary in English](docs/en/GLOSSARY.md)
- [README do projeto em inglês](README.md)

## API disponível

A API usa HTTP Basic: cadastre a conta e envie o usuário e a senha em cada
requisição protegida. As senhas são armazenadas com BCrypt. Cada conta acessa
somente seus próprios itens do pantry.

- `POST /api/users/register` - cria uma conta;
- `POST /api/auth/login` e `GET /api/users/me` - retornam a conta autenticada;
- `GET|POST /api/pantry-items` - lista ou cria itens;
- `GET|PUT|DELETE /api/pantry-items/{itemId}` - consulta, atualiza ou remove;
- `GET|POST /api/pantry-items/{itemId}/movements` - consulta ou registra movimentações.

Movimentos aceitos: `ENTRY`, `WITHDRAWAL` e `ADJUSTMENT`. Para ajuste, `quantity`
representa o novo saldo desejado; o histórico registra a diferença e os saldos
anterior e final no motivo. `MEAL_CONSUMPTION` é reservado para o fluxo de refeições.

## Diagrama de classes UML

O diagrama de domínio é descrito em PlantUML em
`docs/diagrams/domain-model.puml`. Gere os arquivos PNG e SVG pela linha de
comando com:

```bash
./scripts/generate-domain-class-diagram.sh
```

O pipeline de build também gera os diagramas e publica ambos como artefato
`domain-class-diagram` da execução do GitHub Actions.

![Diagrama UML das classes de domínio do PantryFit](docs/diagrams/domain-model.png)

## Detecção de code smells

Execute o PMD pela linha de comando para gerar o relatório HTML em
`target/reports/pmd.html`:

```bash
./mvnw --batch-mode --no-transfer-progress pmd:pmd
```

O relatório usa regras de boas práticas, design e performance. A pipeline também
executa a análise e publica o relatório como artefato `pmd-code-smells`. A
presença de achados, por si só, não reprova o build. Um canário intencional em
`src/test/java/br/com/pantryfit/PmdCodeSmellCanaryTest.java` permite à pipeline
confirmar que a regra `ForLoopCanBeForeach` está sendo detectada.

## Como executar

Requisitos:

- Java 21 ou superior;
- Maven ou o Maven Wrapper;
- Docker e Docker Compose.

Execute a aplicação localmente com:

```bash
./mvnw spring-boot:run
```

Verifique o padrão de codificação Java usando as regras do Google Java Style:

```bash
./mvnw checkstyle:check
```

Verifique código duplicado com o PMD CPD:

```bash
./mvnw pmd:cpd-check
```

Verifique a conformidade de camadas da aplicação com o ArchUnit:

```bash
./mvnw --batch-mode --no-transfer-progress -Dtest=LayerArchitectureTest test
```

A mesma verificação é executada automaticamente durante `./mvnw verify` e nos
pipelines de CI.

## Licença

A licença do projeto ainda não foi definida.
