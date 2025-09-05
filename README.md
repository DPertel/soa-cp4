# Integrantes
- Deivison Pertel - RM 550803
- Eduardo Akira - RM 98713
- Wesley Souza - RM 97874
## Autoescola API

API REST com Spring Boot para cadastro de Instrutores, Alunos e Agendamento de Instruções.

## Requisitos
- Java 17+
- Maven
- PostgreSQL

## Como executar
1. Ajuste `src/main/resources/application.yml` com suas credenciais de banco.
2. Crie o banco (ex: `autoescola`) e rode a aplicação:

```bash
mvn spring-boot:run
```

Acesse Swagger UI em: `http://localhost:8080/swagger-ui.html`
