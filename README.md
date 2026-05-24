# 21shop

A RESTful Spring Boot application for managing a simple shop, with clients, products and orders.

## Tech Stack

- **Java 17**, **Spring Boot 3**
- **Spring Data JPA** + **H2** (in-memory database)
- **Lombok** for boilerplate reduction
- **JUnit 5** + **Mockito** for testing

## Package Structure

The project is organized by domain area:

```
org.example
├── client/      → client management
├── order/       → order management
├── product/     → product management
├── exception/   → global exception handling
└── utils/       → shared mapping utilities
```

Each domain contains: `controller`, `dto`, `entity`, `model`, `repository`, `service`.

## API Endpoints

### Clients
| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/clients` | Create a new client |
| `GET` | `/clients` | Get all clients |

### Products
| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/products` | Create a new product |
| `GET` | `/products` | Get all products |

### Orders
| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/orders` | Create a new order |
| `GET` | `/orders` | Get all active orders |
| `PATCH` | `/orders/{id}` | Update an order |
| `DELETE` | `/orders/{id}` | Soft-delete an order |

## Order Status

Orders follow a simple lifecycle:

```
STARTED → COMPLETED
```

An order is created with status `STARTED`. It can be updated to `COMPLETED` via the update endpoint.
Orders in `COMPLETED` status cannot be updated or deleted.

## Concurrency

Order creation uses **optimistic locking** (`@Version` on `ProductEntity`) to prevent race conditions when multiple orders for the same product are placed simultaneously. Concurrent conflicts return `409 Conflict`.

## Building the App

```bash
mvn clean install
```

## Running the App

```bash
mvn spring-boot:run
```

The H2 console is available at [http://localhost:8080/h2-console](http://localhost:8080/h2-console).

## Running Tests

```bash
mvn test
```

