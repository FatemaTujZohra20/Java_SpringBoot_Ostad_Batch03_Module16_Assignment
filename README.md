# Warehouse Management System

A Spring Boot REST API for managing warehouse product inventory, built as **Module 16 Assignment (Ostad Batch 03)**. The focus of this module is *building and testing* — the service ships with unit tests for the service layer and slice tests for the web layer.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.5.11 |
| Persistence | Spring Data JPA (Hibernate) |
| Database | H2 (in-memory) |
| Boilerplate | Lombok |
| Testing | JUnit 5, Mockito, MockMvc, Spring Boot Test |
| Build | Maven (wrapper included) |

---

## Project Structure

```
src/
├── main/
│   ├── java/com/assignment16/warehouse_management_system/
│   │   ├── WarehouseManagementSystemApplication.java
│   │   ├── controller/ProductController.java     # REST endpoints
│   │   ├── service/ProductService.java           # Business logic
│   │   ├── repository/ProductRepository.java     # JpaRepository<Product, Long>
│   │   └── model/Product.java                    # JPA entity
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/assignment16/warehouse_management_system/
        ├── WarehouseManagementSystemApplicationTests.java
        ├── controller/ProductControllerTest.java  # @WebMvcTest + MockMvc
        └── service/ProductServiceTest.java        # @ExtendWith(MockitoExtension)
```

Classic three-layer separation: the controller only handles HTTP concerns, the service owns business rules, and the repository handles persistence. Dependencies are injected via constructors, which is what makes both test classes easy to mock.

---

## Domain Model

`Product` maps to the `products` table:

| Field | Type | Constraints |
|---|---|---|
| `id` | `long` | Primary key, `IDENTITY` generation |
| `name` | `String` | `NOT NULL`, `UNIQUE` |
| `quantity` | `Integer` | `NOT NULL` |
| `price` | `double` | `NOT NULL` |

---

## API Endpoints

Base path: `/products`

### Create a product

```http
POST /products
Content-Type: application/json
```

```json
{
  "name": "Wireless Mouse",
  "quantity": 50,
  "price": 25.99
}
```

**Response — `201 Created`**

```json
{
  "id": 1,
  "name": "Wireless Mouse",
  "quantity": 50,
  "price": 25.99
}
```

---

### Retrieve a product by ID

```http
GET /products/{id}
```

**Response — `200 OK`**

```json
{
  "id": 1,
  "name": "Wireless Mouse",
  "quantity": 50,
  "price": 25.99
}
```

**Response — `404 Not Found`** when the ID does not exist.

---

### Update stock quantity

```http
PUT /products/{id}/stock
Content-Type: application/json
```

```json
{
  "quantity": 100
}
```

**Response — `200 OK`** with the updated product, or **`404 Not Found`** if the ID does not exist.

---

## Getting Started

### Prerequisites

- JDK 21+
- Maven 3.9+ (or use the bundled wrapper)

### Run

```bash
git clone https://github.com/FatemaTujZohra20/Warehouse-Management--Java_SpringBoot_Ostad_Batch03_Module16_Assignment.git
cd Warehouse-Management--Java_SpringBoot_Ostad_Batch03_Module16_Assignment

./mvnw spring-boot:run        # macOS / Linux
mvnw.cmd spring-boot:run      # Windows
```

The API starts on `http://localhost:8080`.

### Package

```bash
./mvnw clean package
java -jar target/warehouse_management_system-0.0.1-SNAPSHOT.jar
```

---

## Database Access

The app uses an in-memory H2 instance (`jdbc:h2:mem:warehouse_managementdb`) with `DB_CLOSE_DELAY=-1`, so data lives for the lifetime of the JVM and is wiped on restart.

The H2 console is enabled at **http://localhost:8080/h2-console**

| Setting | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:warehouse_managementdb` |
| Username | `sa` |
| Password | *(empty)* |

Handy verification queries:

```sql
SELECT * FROM products;
SELECT * FROM products WHERE id = 1;
```

---

## Testing

```bash
./mvnw test
```

### Service layer — `ProductServiceTest`

Pure unit tests using `@ExtendWith(MockitoExtension.class)`, with `@Mock ProductRepository` injected into `@InjectMocks ProductService`. No Spring context is started, so these run fast.

- Saving a product delegates to the repository and returns the persisted entity (verified with `verify(..., times(1))`)
- Fetching an existing ID returns a populated `Optional`
- Fetching a missing ID returns an empty `Optional`

### Web layer — `ProductControllerTest`

A `@WebMvcTest(ProductController.class)` slice test. Only the web layer is loaded; `ProductService` is replaced with a `@MockitoBean`, and `MockMvc` drives the requests while `ObjectMapper` serialises the payloads.

- `POST /products` → `201 Created`, with `$.id` and `$.name` asserted via `jsonPath`
- `GET /products/{id}` → `200 OK` for an existing product
- `GET /products/{id}` → `404 Not Found` for a missing product

### Context test — `WarehouseManagementSystemApplicationTests`

A `@SpringBootTest` smoke test confirming the application context loads and all beans wire correctly.

---

## Possible Improvements

Ideas for extending the project beyond the assignment scope:

- Replace the raw `Product` entity in request/response bodies with dedicated DTOs, and wire up `spring-boot-starter-validation` (already on the classpath) with `@Valid`, `@NotBlank`, `@Positive`
- Swap `RuntimeException` for a custom `ProductNotFoundException` handled by a `@RestControllerAdvice`, returning a structured error body instead of a bare 404
- Add the remaining CRUD operations (list all, update, delete) with pagination on the list endpoint
- Introduce a typed `StockUpdateRequest` record in place of `Map<String, Integer>`
- Add `@Transactional` on write operations in the service
- Add OpenAPI docs via springdoc, and a CI workflow running `mvn verify`
- Swap H2 for PostgreSQL with Testcontainers for integration tests

---

## Author

**Fatema Tuj Zohra** — Ostad Batch 03, Module 16 Assignment
