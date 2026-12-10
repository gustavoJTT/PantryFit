# Atributos dos requisitos do PantryFit

Foram definidos seis atributos para descrever e acompanhar cada requisito:

1. **Identificador**: código único e estável (RF, QR ou R).
2. **Tipo**: funcional, qualidade ou restrição.
3. **Descrição**: comportamento ou condição exigida.
4. **Origem**: registro do projeto que documenta a necessidade.
5. **Prioridade**: importância acordada para planejamento; está pendente de confirmação com os stakeholders.
6. **Critério de verificação**: evidência observável usada para avaliar atendimento.

As prioridades estão marcadas como **A definir** porque não há priorização
formal registrada no repositório. Os critérios de verificação resumem os
critérios já descritos no documento de visão; para requisitos sem medida objetiva,
indicam a verificação compatível com a descrição existente.

| Identificador | Tipo | Descrição | Origem | Prioridade | Critério de verificação |
| :--- | :--- | :--- | :--- | :--- | :--- |
| RF01 | Funcional | Permitir cadastrar alimentos. | VISAO, §3.2 | A definir | Criar item e confirmar que fica persistido e consultável. |
| RF02 | Funcional | Registrar unidade de medida e categoria do alimento. | VISAO, §§2.1 e 3.2 | A definir | Cadastrar item e conferir unidade e categoria retornadas. |
| RF03 | Funcional | Controlar a quantidade disponível em estoque. | VISAO, §§2.1 e 3.2 | A definir | Conferir o saldo após operações válidas de estoque. |
| RF04 | Funcional | Permitir entradas e saídas de produtos. | VISAO, §§2.1 e 3.2 | A definir | Registrar entrada/saída e verificar saldo e histórico. |
| RF05 | Funcional | Registrar refeições com data e tipo de refeição. | VISAO, §3.2 | A definir | Registrar refeição e consultar data e tipo informados. |
| RF06 | Funcional | Associar ingredientes e quantidades às refeições. | VISAO, §§2.1 e 3.2 | A definir | Registrar ingredientes/quantidades e consultar a associação. |
| RF07 | Funcional | Calcular as calorias da refeição. | VISAO, §§2.1 e 3.2 | A definir | Comparar o resultado com valor esperado para ingredientes conhecidos. |
| RF08 | Funcional | Calcular os macronutrientes da refeição. | VISAO, §§2.1 e 3.2 | A definir | Comparar os macronutrientes calculados com valores esperados. |
| RF09 | Funcional | Atualizar o estoque automaticamente ao registrar uma refeição. | VISAO, §§2.1 e 3.2 | A definir | Registrar consumo e conferir a baixa correspondente no estoque. |
| RF10 | Funcional | Fornecer histórico de refeições e movimentações de estoque. | VISAO, §§2.1 e 3.2 | A definir | Consultar registros anteriores de refeições e movimentos. |
| RF11 | Funcional | Permitir consultas por período e categoria. | VISAO, §3.2 | A definir | Consultar com filtros e conferir que somente resultados correspondentes são retornados. |
| RF12 | Funcional | Garantir consistência entre estoque e consumo. | VISAO, §3.2 | A definir | Verificar saldos após consumo e confirmar que operações inválidas não geram divergência. |
| QR01 | Qualidade | Implementar os fluxos RF01–RF12; testes de aceitação devem passar e cálculos respeitar a tolerância definida. | VISAO, §3.2 | A definir | Executar os cenários de aceitação; conferir tolerância nutricional máxima de 0,01. |
| QR02 | Qualidade | Responder operações comuns em até 2 s no percentil 95, com até 20 requisições simultâneas. | VISAO, §3.2 | A definir | Executar teste de carga e medir latência, erros e vazão. |
| QR03 | Qualidade | Garantir atomicidade entre registro de refeição e baixa de estoque, sem saldo negativo. | VISAO, §3.2 | A definir | Executar cenários de falha e inválidos; conferir rollback e ausência de saldo negativo. |
| QR04 | Qualidade | Manter endpoints consistentes e erros de validação em JSON com códigos HTTP adequados. | VISAO, §3.2 | A definir | Aplicar lista de verificação aos endpoints e respostas de erro. |
| QR05 | Qualidade | Validar dados recebidos e verificar dependências quanto a vulnerabilidades conhecidas. | VISAO, §3.2 | A definir | Testar entradas inválidas e executar OWASP Dependency-Check; CVSS ≥ 7 deve falhar a compilação. |
| QR06 | Qualidade | Manter camadas com responsabilidades separadas, baixo acoplamento e testes das regras de negócio. | VISAO, §3.2 | A definir | Revisar arquitetura/código e executar testes automatizados dos cenários principais e de erro. |
| QR07 | Qualidade | Funcionar com Java 21, Spring Boot e PostgreSQL, usando HTTP e JSON. | VISAO, §3.2 | A definir | Executar `./mvnw test` e testes de integração no ambiente de referência. |
| QR08 | Qualidade | Permitir reproduzir o ambiente documentado, preferencialmente com Docker/Compose. | VISAO, §3.2 | A definir | Criar o ambiente em máquina limpa e executar aplicação e testes sem alterações manuais. |
| R01 | Restrição | Usar Java 21 e Spring Boot. | VISAO, §3.2; `pom.xml` | A definir | Conferir versões configuradas e compilar a aplicação. |
| R02 | Restrição | Usar PostgreSQL como banco relacional principal. | VISAO, §3.2; configuração da aplicação | A definir | Iniciar com PostgreSQL e executar persistência/migrações. |
| R03 | Restrição | Separar apresentação, serviço, persistência e domínio. | VISAO, §3.2; ARQUITETURA | A definir | Executar os testes ArchUnit de dependências entre camadas. |
| R04 | Restrição | Usar API HTTP e JSON na comunicação externa. | VISAO, §3.2 | A definir | Verificar contratos e respostas HTTP/JSON dos endpoints. |
| R05 | Restrição | Preservar integridade e transacionalidade em operações de estoque/refeições. | VISAO, §3.2 | A definir | Testar operações válidas e falhas, conferindo rollback e integridade. |
| R06 | Restrição | Priorizar backend, persistência e regras; deixar interface complexa, autenticação avançada e integrações externas fora do escopo inicial. | VISAO, §3.2 | A definir | Comparar entregas com os limites de escopo documentados. |
| R07 | Restrição | Reproduzir o ambiente de desenvolvimento e teste por Docker/Compose quando disponível. | VISAO, §3.2; configuração do ambiente | A definir | Subir ambiente documentado sem modificar regras de negócio. |
| R08 | Restrição | Preservar compatibilidade com requisitos, contratos da API e dados persistidos, salvo migração aprovada. | VISAO, §3.2 | A definir | Revisar mudanças e executar testes de compatibilidade/migração antes de integrar. |

## Observação sobre a origem

O repositório registra os requisitos no documento de visão, mas não contém
evidências identificáveis de entrevistas, questionários ou atas de elicitação.
Assim, a coluna **Origem** aponta para os registros disponíveis, sem atribuir
fontes primárias que não estão documentadas. A prioridade deve ser preenchida
após validação com o professor/orientador e demais stakeholders pertinentes.
