# BackEnd REST-Assured API Automation

Automated API test suite built with **Java**, **REST Assured**, and **JUnit 4**, covering three independent public REST APIs:

- **[JSONPlaceholder](https://jsonplaceholder.typicode.com/)** — fake REST API for posts (GET, POST, PUT, PATCH, DELETE)
- **[DummyRestApiExample](https://dummy.restapiexample.com/)** — Employee CRUD API
- **[DummyJSON Products](https://dummyjson.com/products)** — Product catalog CRUD API

Each API is tested through a clean layered architecture: HTTP clients, request/response models, object builders, and data factories — keeping test classes focused purely on assertions.

## Tech Stack

| Tool | Purpose |
|---|---|
| Java | Programming language |
| Maven | Build tool & dependency management |
| REST Assured 5.4.0 | HTTP request/response handling & fluent API testing |
| JUnit 4.13.2 | Test framework (`@Test`) |
| Lombok 1.18.42 | Boilerplate reduction (`@Builder`, `@Data`, getters/setters) on models |
| Jackson Databind 2.15.2 | JSON (de)serialization of request/response bodies |

## Project Structure

```
BackendAutomation/
├── pom.xml
└── src
    ├── main/java
    │   ├── client/                          # REST Assured HTTP clients (one per API)
    │   │   ├── JsonPlaceHolderClient.java   # GET/POST/PUT/PATCH/DELETE for /posts
    │   │   ├── EmployeeClient.java          # GET/POST/PUT/DELETE for /employees
    │   │   └── ProductsClient.java          # GET/POST/PUT/DELETE for /products
    │   │
    │   ├── models/request/                  # Lombok @Builder request POJOs
    │   │   ├── JsonPlaceHolderRequestPOSTPUT.java
    │   │   ├── EmployeeRequestPOSTPUT.java
    │   │   └── ProductsRequestPOSTPUT.java
    │   │
    │   ├── models/response/                 # Response POJOs (deserialization targets)
    │   │   ├── JsonPlaceholderResponseGET.java / JsonPlaceHolderResponsePOSTPUT.java
    │   │   ├── EmployeeResponseGET.java / EmployeeResponsePOSTPUT.java / EmployeeResponseDelete.java
    │   │   ├── ProductsResponseGET.java / ProductsResponsePOSTPUT.java / ProductsResponseDELETE.java
    │   │   ├── Dimensions.java / Reviews.java / Meta.java   # Nested product objects
    │   │
    │   ├── objectBuilder/                   # Default/baseline request bodies (Builder pattern)
    │   │   ├── JsonPlaceHolderPOSTPUT.java
    │   │   ├── EmployeePOSTPUT.java
    │   │   └── ProductsPOSTPUT.java
    │   │
    │   ├── data/                            # Fluent factories to override/customize request fields
    │   │   ├── JsonPlaceDataFactoryPOSTPUT.java
    │   │   ├── EmployeeDataFactoryPOSTPUT.java
    │   │   └── ProductsDataFactoryPOSTPUT.java
    │   │
    │   └── utils/Configuration.java         # Base URLs for all APIs under test
    │
    └── test/java/jsonplaceholdertests/
        ├── JsonPlaceHolderTest.java         # /posts API test cases
        ├── EmployeesTest.java               # /employees API test cases
        └── ProductsTest.java                # /products API test cases
```

## Architecture

Each API follows the same four-layer pattern:

1. **Client** (`client/`) — wraps the raw REST Assured call (`given().contentType(...).when()...`) for a single endpoint/verb.
2. **Object Builder** (`objectBuilder/`) — returns a default, valid request body using Lombok's `@Builder`.
3. **Data Factory** (`data/`) — wraps a request body and exposes fluent `setX(...)` methods so a test can override only the fields it cares about, then call `.createRequest()`.
4. **Test class** (`test/java/...`) — builds the request via the factory, calls the client, deserializes the response into a response model, and asserts on it.

This keeps request payloads reusable and readable, e.g.:

```java
ProductsRequestPOSTPUT body = new ProductsDataFactoryPOSTPUT(ProductsPOSTPUT.createProductsBody())
        .setTitle("Razer Viper V3")
        .setPrice(59.99)
        .createRequest();

Response response = new ProductsClient().postProduct(body);
```

## APIs Under Test

### 1. JSONPlaceholder — `/posts`
Base URL: `https://jsonplaceholder.typicode.com/posts`

| Method | Endpoint |
|---|---|
| GET | `/posts` — all posts |
| GET | `/posts/{id}` — single post |
| POST | `/posts` — create a post |
| PUT | `/posts/{id}` — full update |
| PATCH | `/posts/{id}` — partial update |
| DELETE | `/posts/{id}` — delete a post |

### 2. DummyRestApiExample — Employees
Base URL: `https://dummy.restapiexample.com/api/v1`

| Method | Endpoint |
|---|---|
| GET | `/employees` — all employees |
| GET | `/employee/{id}` — single employee |
| POST | `/create` — create an employee |
| PUT | `/update/{id}` — update an employee |
| DELETE | `/delete/{id}` — delete an employee |

### 3. DummyJSON — Products
Base URL: `https://dummyjson.com/products`

| Method | Endpoint |
|---|---|
| GET | `/products` — all products |
| GET | `/products/{id}` — single product (including nested `dimensions`, `reviews`, `meta`) |
| POST | `/products/add` — create a product |
| PUT | `/products/{id}` — update a product |
| DELETE | `/products/{id}` — delete a product |

## What's Covered

- **Status code validation** for every endpoint (200/201).
- **Full request/response round-trip validation** — fields sent in the request body are asserted back in the deserialized response (both with default/health-check values and fully customized values).
- **Deep response validation** for nested JSON structures (e.g. product `dimensions`, `reviews[]`, `meta.barcode`).
- **List response validation** (`getAllPosts`, `getAllEmployees`, `getAllProducts`) — status code + non-empty result set.
- **CRUD lifecycle per resource** — Create, Read, Update, Delete for posts, employees, and products.

**20 test methods** across **3 test classes**, exercising **16 endpoints** across 3 APIs.

## Prerequisites

- **JDK 11+**
- **Maven** 3.6+
- Internet access — tests run against live public demo APIs (no local server/mocking required)

## Getting Started

Clone the repository:

```bash
git clone https://github.com/Muki029/BackEnd-RestAssured-APIAutomation.git
cd BackEnd-RestAssured-APIAutomation
```

Install dependencies:

```bash
mvn clean install
```

## Running the Tests

Run the full test suite:

```bash
mvn test
```

Run a single test class:

```bash
mvn test -Dtest=ProductsTest
```

Run a single test method:

```bash
mvn test -Dtest=ProductsTest#getSingleProductTest
```

## Notes

- Since the APIs under test are public demo/sandbox services, some "successful" write operations (POST/PUT/DELETE) are simulated by the API itself (e.g. JSONPlaceholder and DummyJSON return a realistic response without persisting the change) — tests validate the contract/response shape rather than actual persisted state.
- `RestAssured.given().log().all()` is used throughout so every request is logged for easy debugging.

## Author

Muhamed Mavmudoski ([@Muki029](https://github.com/Muki029))
