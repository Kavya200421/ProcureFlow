# ProcureFlow – Supplier & Purchase Order Management API

A beginner-friendly Spring Boot REST API that simulates a small procurement
workflow (suppliers + purchase orders), with one AI-powered feature that
generates a plain-English summary of a purchase order using an LLM API.

Built as a practice/portfolio project for Java Spring Boot fresher interviews,
inspired by Source-to-Pay procurement platforms like Zycus.

## Features

- Full CRUD for Suppliers (create, read, update, delete, filter by category)
- Full CRUD for Purchase Orders, linked to a Supplier
- Auto-calculated `totalAmount` (`quantity × unitPrice`) — never trusted from the client
- Order status workflow: CREATED → APPROVED / REJECTED → COMPLETED
- AI-Powered Purchase Order Summary (`POST /api/orders/{id}/summary`)
- Input validation (`@NotBlank`, `@Email`, `@Positive`, etc.)
- Centralized exception handling with clean 404 / 400 / 500 responses

## Tech Stack

- Java 17
- Spring Boot 3.3 (Spring Web, Spring Data JPA, Spring Validation)
- MySQL
- Maven
- An LLM API (OpenAI-style Chat Completions endpoint) called via `RestTemplate`

## Architecture

```
Controller  -> handles HTTP requests/responses only
Service     -> business logic (calculations, rules, orchestration)
Repository  -> talks to the database (Spring Data JPA)
Entity      -> maps Java objects to database tables
DTO         -> shapes of data sent to / received from the client
Exception   -> centralized error handling
Config      -> beans Spring needs help creating (e.g. RestTemplate)
```

Request flow example:

```
Postman -> SupplierController -> SupplierService -> SupplierRepository -> MySQL
```

AI feature flow:

```
Postman -> PurchaseOrderController -> PurchaseOrderService (fetch order)
        -> AiSummaryService -> LLM API -> summary text -> back to Postman
```

## Project Structure

```
src/main/java/com/procureflow/
├── ProcureFlowApplication.java
├── controller/
│   ├── SupplierController.java
│   └── PurchaseOrderController.java
├── service/
│   ├── SupplierService.java
│   ├── PurchaseOrderService.java
│   └── AiSummaryService.java
├── repository/
│   ├── SupplierRepository.java
│   └── PurchaseOrderRepository.java
├── entity/
│   ├── Supplier.java
│   ├── PurchaseOrder.java
│   ├── SupplierStatus.java
│   └── OrderStatus.java
├── dto/
│   ├── SupplierRequestDto.java
│   ├── SupplierResponseDto.java
│   ├── PurchaseOrderRequestDto.java
│   ├── PurchaseOrderResponseDto.java
│   ├── OrderStatusUpdateDto.java
│   └── OrderSummaryResponseDto.java
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── ApiError.java
│   └── GlobalExceptionHandler.java
└── config/
    └── AppConfig.java
```

## API Endpoints

### Suppliers
| Method | URL | Description |
|---|---|---|
| POST | /api/suppliers | Create a supplier |
| GET | /api/suppliers | List all suppliers |
| GET | /api/suppliers/{id} | Get one supplier |
| PUT | /api/suppliers/{id} | Update a supplier |
| DELETE | /api/suppliers/{id} | Delete a supplier |
| GET | /api/suppliers/category/{category} | Filter suppliers by category |

### Purchase Orders
| Method | URL | Description |
|---|---|---|
| POST | /api/orders | Create an order |
| GET | /api/orders | List all orders |
| GET | /api/orders/{id} | Get one order |
| PUT | /api/orders/{id} | Update an order |
| DELETE | /api/orders/{id} | Delete an order |
| PUT | /api/orders/{id}/status | Update order status |
| GET | /api/orders/supplier/{supplierId} | List orders for a supplier |
| POST | /api/orders/{id}/summary | Get an AI-generated summary of the order |

## Database Setup

1. Install MySQL and create a database:
   ```sql
   CREATE DATABASE procureflow_db;
   ```
2. Open `src/main/resources/application.properties` and replace:
   ```
   spring.datasource.username=<YOUR_MYSQL_USERNAME>
   spring.datasource.password=<YOUR_MYSQL_PASSWORD>
   ```
   with your actual local MySQL credentials.
3. Tables are created automatically on first run (`spring.jpa.hibernate.ddl-auto=update`).

## How to Run

1. Set your LLM API key as an environment variable (needed only for the AI summary endpoint):
   ```
   export OPENAI_API_KEY=sk-xxxxxxxx
   ```
2. From the project root:
   ```
   mvn spring-boot:run
   ```
3. The API is now available at `http://localhost:8080`.

## Testing with Postman

Example — create a supplier:

```
POST http://localhost:8080/api/suppliers
Content-Type: application/json

{
  "supplierName": "ABC Technologies",
  "email": "abc@example.com",
  "phone": "9876543210",
  "category": "IT",
  "status": "ACTIVE"
}
```

Example — get an AI summary:

```
POST http://localhost:8080/api/orders/1/summary
```
Returns:
```json
{
  "orderId": 1,
  "summary": "This purchase order contains 10 laptops from ABC Technologies with a total value of 500000. The order is currently CREATED."
}
```

(See the full Postman guide in the chat/interview-prep notes for every endpoint.)

## AI Feature Explanation

`POST /api/orders/{id}/summary` loads the order from MySQL, builds a short
text prompt describing it (supplier, product, quantity, price, status),
sends that prompt to an LLM's Chat Completions API using `RestTemplate`,
and returns the generated sentence to the client. No agents, RAG, or vector
databases — just one HTTP call to a text-generation API, the same way you'd
call any other third-party REST API.

## Future Improvements

- Add pagination and sorting to list endpoints
- Add Spring Security with basic authentication
- Add automated unit/integration tests
- Cache AI summaries so repeated calls don't hit the LLM API again
- Add a supplier performance/analytics endpoint
---

## Screenshots

ProcureFlow is API-only — there is no UI. These are real screenshots of the API returning JSON.

### Purchase orders

![Purchase orders API response](docs/screenshots/procureflow-api-orders.png)

### Suppliers

![Suppliers API response](docs/screenshots/procureflow-api-suppliers.png)

### Demo video

[Watch the demo video (15.5s)](docs/demo-video.mp4) — assembled from 31 real screenshots of the live apps; it is not a continuous screen recording.
