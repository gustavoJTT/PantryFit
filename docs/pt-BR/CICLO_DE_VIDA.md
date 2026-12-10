# Ciclo de vida dos requisitos do PantryFit

Este ciclo foi definido para o contexto do PantryFit: um projeto acadêmico em
evolução, com requisitos registrados no documento de visão e funcionalidades
implementadas gradualmente na API. O fluxo abaixo é uma proposta própria,
inspirada em práticas de engenharia de requisitos, e não uma reprodução de um
diagrama do CPRE.

## Diagrama de estados

```mermaid
stateDiagram-v2
    direction LR
    [*] --> Proposto
    Proposto --> Especificado: objetivo e critério registrados
    Especificado --> Aprovado: responsável confirma escopo e entendimento
    Especificado --> Proposto: esclarecer ou renegociar
    Aprovado --> Planejado: priorizado para uma iteração
    Planejado --> EmDesenvolvimento: trabalho iniciado
    EmDesenvolvimento --> Implementado: código ou configuração concluídos
    Implementado --> Verificado: testes técnicos aprovados
    Verificado --> Validado: critérios aceitos pelo usuário ou docente
    Validado --> EmOperacao: disponibilizado no produto
    Aprovado --> EmRevisao: conflito de escopo ou impacto identificado
    EmDesenvolvimento --> EmRevisao: conflito de escopo ou impacto identificado
    Implementado --> EmRevisao: conflito de escopo ou impacto identificado
    EmRevisao --> Especificado: entendimento atualizado
    EmRevisao --> Retirado: decisão registrada
    EmDesenvolvimento --> Especificado: alteração de entendimento
    Implementado --> Especificado: defeito ou mudança de requisito
    Verificado --> Especificado: falha ou mudança de requisito
    Proposto --> Retirado: fora do escopo ou rejeitado
    Especificado --> Retirado: fora do escopo ou rejeitado
    Aprovado --> Retirado: decisão registrada
    EmOperacao --> Especificado: solicitação de mudança
    Retirado --> [*]
```

O estado **Validado** exige confirmação de que o requisito atende à necessidade
de quem solicitou; passar nos testes técnicos, por si só, não é essa confirmação.
Mudanças retornam a **Especificado** para que o impacto e os critérios sejam
revistos antes de novo planejamento. **Em revisão** sinaliza divergência de
escopo ou impacto ainda sem decisão. **Retirado** mantém o registro histórico do
requisito, em vez de apagá-lo.

## Estado atual dos requisitos

Os estados abaixo são uma fotografia do repositório em 10/12/2026. Como não há
registro de aprovação formal, aceite do usuário ou implantação publicada, o
documento não atribui esses estados sem evidência. **Especificado** significa que
o requisito aparece no documento de visão; **Implementado** indica suporte
observável na API ou configuração; **Em desenvolvimento (parcial)** indica que
parte do requisito existe, mas o fluxo completo ainda não está disponível.

| Requisito | Estado atual | Evidência / observação |
| :--- | :--- | :--- |
| RF01 — Cadastrar alimentos | Implementado | Há endpoints de cadastro e serviço para itens do pantry. |
| RF02 — Registrar unidade de medida e categoria | Implementado | O cadastro de itens inclui unidade e categoria. |
| RF03 — Controlar quantidade em estoque | Implementado | O item mantém quantidade e o serviço atualiza o saldo. |
| RF04 — Registrar entradas e saídas | Implementado | A API registra movimentos de estoque; há regras para entrada, retirada e ajuste. |
| RF05 — Registrar refeições com data e tipo | Especificado | Está no documento de visão, mas não há fluxo de API de refeições. |
| RF06 — Associar ingredientes e quantidades às refeições | Especificado | Há entidades de domínio, mas não o fluxo completo de aplicação/API. |
| RF07 — Calcular calorias da refeição | Especificado | Não há serviço/API de refeições que realize o cálculo. |
| RF08 — Calcular macronutrientes da refeição | Especificado | Não há serviço/API de refeições que realize o cálculo. |
| RF09 — Baixar estoque ao registrar refeição | Especificado | O movimento `MEAL_CONSUMPTION` ainda não pode ser criado manualmente e depende do fluxo de refeição. |
| RF10 — Manter histórico de refeições e movimentos | Em desenvolvimento (parcial) | Existe consulta ao histórico de movimentos de estoque; o histórico de refeições não está disponível. |
| RF11 — Consultar dados por período e categoria | Especificado | Não há endpoints de consulta por período/categoria identificados. |
| RF12 — Manter consistência entre estoque e consumo | Em desenvolvimento (parcial) | Movimentos de estoque têm validações e transação; a integração com consumo de refeições não está implementada. |
| QR01 — Adequação funcional | Em desenvolvimento (parcial) | Há funcionalidades e testes, mas os requisitos de refeições ainda não estão cobertos. |
| QR02 — Eficiência de desempenho | Especificado | O limite de resposta está definido; não há resultados de teste de carga registrados. |
| QR03 — Confiabilidade e atomicidade | Em desenvolvimento (parcial) | Movimentos de estoque são transacionais; o fluxo conjunto de refeição e baixa de estoque falta. |
| QR04 — Usabilidade e operabilidade da API | Em desenvolvimento (parcial) | Há API e tratamento de erros; não há avaliação documentada pela lista de verificação prevista. |
| QR05 — Segurança | Em desenvolvimento (parcial) | Há autenticação e validação de entrada; não há evidência no documento de visão de que todas as medições de segurança foram concluídas. |
| QR06 — Manutenibilidade | Implementado | Há separação em camadas e testes automatizados de regras e arquitetura. |
| QR07 — Compatibilidade | Implementado | O projeto está configurado para Java 21, Spring Boot, PostgreSQL, HTTP e JSON. |
| QR08 — Portabilidade | Implementado | O repositório inclui configuração de contêiner e ambiente reproduzível. |
| R01 — Java 21 e Spring Boot | Implementado | Tecnologias definidas na configuração do projeto. |
| R02 — PostgreSQL como banco relacional principal | Implementado | A configuração principal utiliza PostgreSQL. |
| R03 — Separação entre camadas | Implementado | Pacotes separados e verificação arquitetural automatizada. |
| R04 — API HTTP com JSON | Implementado | A API expõe endpoints HTTP e contratos JSON. |
| R05 — Integridade e transações para estoque/refeições | Em desenvolvimento (parcial) | Movimentos de estoque são transacionais; operações de refeição não estão disponíveis. |
| R06 — Priorizar backend e deixar recursos avançados fora do escopo inicial | Em revisão | A visão exclui autenticação do escopo inicial, mas a API atual já oferece cadastro e autenticação HTTP Basic. A decisão de escopo precisa ser atualizada. |
| R07 — Reproduzir ambiente com Docker/Compose | Implementado | Há configuração de ambiente com contêineres no repositório. |
| R08 — Preservar compatibilidade ao evoluir | Especificado | A regra está documentada; sua aplicação depende de controle de mudanças futuro. |

Esses estados descrevem evidências no código e na documentação, não aprovação
formal dos requisitos. A lista deve ser atualizada quando houver validação com o
usuário/docente ou mudança relevante no escopo.
