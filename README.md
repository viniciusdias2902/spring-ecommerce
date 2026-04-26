# Ecommerce

API REST de e-commerce construída com Spring Boot 4, Java 25 e MariaDB. Expõe endpoints para gerenciamento de usuários e pedidos, com persistência via Spring Data JPA.

## Stack

- Java 25
- Spring Boot 4.0.6 (Web MVC, Data JPA)
- MariaDB 11
- Maven (com wrapper)
- Docker Compose

## Estrutura

```
src/main/java/tech/viniciusdias/ecommerce
├── controller        # Endpoints REST
│   └── dto           # Records de request/response
├── entity            # Entidades JPA
├── execption         # Exceções de domínio
├── repository        # Spring Data repositories
└── service           # Regras de negócio
```

## Pré-requisitos

- JDK 25
- Docker e Docker Compose

## Como executar

1. Suba o banco de dados:

   ```bash
   docker compose -f docker/docker-compose.yml up -d
   ```

2. Rode a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

A aplicação sobe em `http://localhost:8080`. O schema é criado/atualizado automaticamente pelo Hibernate (`ddl-auto=update`) e o `data.sql` insere produtos e tags de exemplo na inicialização.

## Endpoints

### Usuários

| Método | Rota              | Descrição                        |
|--------|-------------------|----------------------------------|
| POST   | `/users`          | Cria um usuário                  |
| GET    | `/users`          | Lista usuários (paginado)        |
| GET    | `/users/{userId}` | Busca usuário por id             |
| DELETE | `/users/{userId}` | Remove usuário                   |

Exemplo de payload de criação:

```json
{
  "fullName": "Vinicius Dias",
  "street": "Rua Exemplo",
  "number": 123,
  "additionalAddressInformation": "Apto 1"
}
```

### Pedidos

| Método | Rota                | Descrição                   |
|--------|---------------------|-----------------------------|
| POST   | `/orders`           | Cria um pedido              |
| GET    | `/orders`           | Lista pedidos (paginado)    |
| GET    | `/orders/{orderId}` | Busca pedido por id         |

Exemplo de payload de criação:

```json
{
  "userId": "uuid-do-usuario",
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 3, "quantity": 1 }
  ]
}
```

Listagens aceitam `page` e `pageSize` como query params (defaults `0` e `10`).

## Configuração

Os parâmetros de banco ficam em `src/main/resources/application.properties` e por padrão apontam para o serviço definido em `docker/docker-compose.yml`:

- URL: `jdbc:mariadb://localhost:3306/ecommerce`
- Usuário: `ecommerce_user`
- Senha: `ecommerce_pass`

## Uso de IA

Partes deste projeto foram geradas com auxílio de IA, especificamente:

- `docker/docker-compose.yml` — configuração do serviço MariaDB.
- `src/main/resources/application.properties` — configuração de datasource e JPA.
- `src/main/resources/data.sql` — dados de seed para produtos e tags.
- `README.md` — este documento.

O restante do código (entidades, repositories, services, controllers e DTOs) foi escrito manualmente.
