# DocVault API

Backend da plataforma DocVault desenvolvido com Java 21 e Spring Boot.

---

## About

API responsável por:

- gerenciamento de documentos
- autenticação
- armazenamento de arquivos
- processamento de metadados
- health checks da aplicação

---

## Tech Stack

- Java 21
- Spring Boot 3
- Maven
- Spring Web
- Spring Validation
- OpenAPI / Swagger
- YAML configuration

---

## Requirements

Antes de executar o projeto, você precisa ter instalado:

- Java 21
- Maven 3.9+
- Git

---

## Environment Variables

Crie um arquivo `.env` baseado no `.env.example`.

Exemplo:

```env
SERVER_PORT=8080
SERVICE_NAME=docvault-api-java
SPRING_PROFILES_ACTIVE=dev
APP_ENVIRONMENT=dev
````

---

## Running Locally

Clone o projeto:

```bash
git clone https://github.com/seu-user/docvault-api-java.git
```

Entre na pasta:

```bash
cd docvault-api-java
```

Execute:

```bash
mvn spring-boot:run
```

Aplicação disponível em:

```text
http://localhost:8080
```

Swagger/OpenAPI:

```text
http://localhost:8080/swagger-ui.html
```

Health check:

```text
GET /health
```

Resposta esperada:

```json
{
  "status": "ok",
  "service": "docvault-api-java",
  "environment": "dev"
}
```

---

## Available Scripts

### Rodar aplicação

```bash
mvn spring-boot:run
```

### Build do projeto

```bash
mvn clean package
```

### Executar testes

```bash
mvn test
```
