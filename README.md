# Clean Architecture with Spring Boot and MongoDB

Companion project for the [Foojay article](https://foojay.io/) on Clean Architecture with Spring Boot and MongoDB.

A product catalog API built with Clean Architecture principles. The domain and application layers have no Spring or MongoDB dependencies. MongoDB is a pluggable adapter at the outermost layer.

## Prerequisites

- Java 17 or later
- Maven 3.9+
- A MongoDB Atlas cluster (free tier works) or a local MongoDB instance

## Configuration

Update the connection string in `src/main/resources/application.properties` with your MongoDB URI:

```properties
spring.data.mongodb.uri=mongodb+srv://<username>:<password>@<cluster>.mongodb.net/catalog?appName=devrel-tutorial-clean-architecture-with-spring-boot-java
```

For a local MongoDB instance, use:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/catalog?appName=devrel-tutorial-clean-architecture-with-spring-boot-java
```

## Build and run

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

## Seed test data

The project does not include a create-product endpoint. Seed products using `mongosh` (connected to your Atlas cluster or local instance):

```javascript
db.products.insertMany([
  { _id: "p1", name: "Mechanical Keyboard", description: "A compact mechanical keyboard", price: NumberDecimal("89.99"), stock_quantity: 50 },
  { _id: "p2", name: "USB-C Hub", description: "7-port USB-C hub", price: NumberDecimal("34.99"), stock_quantity: 30 },
  { _id: "p3", name: "Monitor Stand", description: "Adjustable monitor stand", price: NumberDecimal("45.00"), stock_quantity: 20 }
])
```

## API endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products` | List all products |
| POST | `/orders` | Create an order |

### Create an order

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{"items": [{"productId": "p1", "quantity": 2}, {"productId": "p2", "quantity": 1}]}'
```

## Project structure

```
dev.farhan.catalog/
  domain/
    model/          → Product, Order, OrderItem
    port/
      in/           → CreateOrderUseCase, GetProductCatalogUseCase
      out/          → ProductRepository, OrderRepository
  application/
    service/        → CreateOrderService, GetProductCatalogService
  adapter/
    in/
      web/          → Controllers, request/response DTOs
    out/
      persistence/  → MongoDB documents, mappers, repository adapters
  BeanConfiguration.java
  CatalogApplication.java
```
