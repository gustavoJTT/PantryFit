# Matriz de rastreabilidade dos requisitos do PantryFit

Esta matriz relaciona cada requisito às fontes documentais disponíveis no
repositório. Ela registra rastreabilidade verificável, sem presumir entrevistas
ou questionários que não estejam documentados.

## Fontes

| Código | Fonte de elicitação/documentação | Uso na matriz |
| :--- | :--- | :--- |
| F1 | [Documento de visão — objetivo, escopo, stakeholders e objetivos](VISAO.md), §§1.1–2.2 | Necessidades do usuário e objetivos do sistema registrados no projeto. |
| F2 | [Documento de visão — requisitos e restrições](VISAO.md), §3.2 | Requisitos funcionais, de qualidade e restrições formalizados. |
| F3 | [README do projeto](../../README.pt-BR.md), objetivo e principais funcionalidades | Resumo do produto e das funcionalidades pretendidas. |
| F4 | [Arquitetura em camadas](ARQUITETURA.md) e [diagrama de domínio](../diagrams/domain-model.puml) | Modelo de domínio e decisões arquiteturais que complementam a especificação. |

> **Limite da evidência:** F1–F4 são registros do projeto, não evidência de
> elicitação primária com pessoas. O repositório consultado não contém ata de
> entrevista, questionário ou registro de validação com usuário/docente. Para
> uma matriz baseada em elicitação primária, substitua ou complemente as fontes
> por esses artefatos, caso tenham sido usados durante a disciplina.

## Matriz

Um **X** indica que a fonte registra ou fundamenta o requisito. A ausência de
marca não significa que a fonte contradiz o requisito.

| Requisito | F1 | F2 | F3 | F4 |
| :--- | :---: | :---: | :---: | :---: |
| RF01 — Cadastrar alimentos | X | X | X | X |
| RF02 — Registrar unidade e categoria | X | X | X | X |
| RF03 — Controlar quantidade em estoque | X | X | X | X |
| RF04 — Registrar entradas e saídas | X | X | X | X |
| RF05 — Registrar refeições com data e tipo | X | X | X | X |
| RF06 — Associar ingredientes e quantidades às refeições | X | X | X | X |
| RF07 — Calcular calorias das refeições | X | X | X | X |
| RF08 — Calcular macronutrientes das refeições | X | X | X | X |
| RF09 — Baixar estoque ao registrar refeição | X | X | X | X |
| RF10 — Consultar histórico de refeições e movimentos | X | X | X | X |
| RF11 — Consultar dados por período e categoria | X | X |  |  |
| RF12 — Manter consistência entre estoque e consumo | X | X | X | X |
| QR01 — Adequação funcional |  | X |  |  |
| QR02 — Eficiência de desempenho |  | X |  |  |
| QR03 — Confiabilidade e atomicidade |  | X |  |  |
| QR04 — Usabilidade e operabilidade | X | X | X |  |
| QR05 — Segurança |  | X |  |  |
| QR06 — Manutenibilidade |  | X |  | X |
| QR07 — Compatibilidade |  | X | X | X |
| QR08 — Portabilidade |  | X | X |  |
| R01 — Java 21 e Spring Boot |  | X | X | X |
| R02 — PostgreSQL |  | X | X | X |
| R03 — Separação em camadas |  | X |  | X |
| R04 — API HTTP e JSON |  | X | X | X |
| R05 — Integridade e transações |  | X |  | X |
| R06 — Prioridade ao backend e limites do escopo | X | X | X |  |
| R07 — Ambiente reproduzível com Docker/Compose |  | X | X |  |
| R08 — Preservar compatibilidade em mudanças |  | X |  | X |

## Como manter a rastreabilidade

Quando uma nova conversa, decisão ou artefato de elicitação for usado, registre
seu identificador, data e localização no repositório nesta página e atualize as
marcas correspondentes. Ao alterar um requisito, preserve seu identificador
quando o significado não mudar; para mudança de significado, registre a revisão
e reavalie os requisitos, testes e componentes afetados.
