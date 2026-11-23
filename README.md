# Project2ArtemMatyrin

My first REST API in Spring Boot (Exercise 16, Task 2). Backend only, no frontend.

The project was created in IntelliJ IDEA with Spring Initializr (Maven, Java, Spring Web, Spring Data JPA, H2 Database, Spring Boot DevTools).
Swagger UI (springdoc-openapi) was added afterwards.

## Project structure

- `product.api` – `ProductController` (`@RestController`) accepts HTTP requests; `request` / `response` hold `ProductRequest`, `UpdateProductRequest` and `ProductResponse`
- `product.domain` – `Product`, a JPA entity (`@Entity`, table `products`)
- `product.repository` – `ProductRepository` (`JpaRepository`) and `OldProductRepository`, the earlier HashMap version
- `product.service` – `ProductService` (`@Service`) with the business logic
- `product.support` – `ProductMapper` (`@Component`), `ProductExceptionSupplier`, `ProductExceptionAdvisor` (`@ControllerAdvice`) and `exception.ProductNotFoundException`
- `shared.api.response` – `ErrorMessageResponse`

## Endpoints

| Method | Path | Result |
|---|---|---|
| POST | `/api/v1/products` | 201 Created |
| GET | `/api/v1/products/{id}` | 200 OK, or 404 if not found |
| GET | `/api/v1/products` | 200 OK (list) |
| PUT | `/api/v1/products/{id}` | 200 OK, or 404 if not found |
| DELETE | `/api/v1/products/{id}` | 204 No Content, or 404 if not found |

Example body for POST: `{"name": "First product"}`, and for PUT: `{"name": "twoAfterUpdate", "id": 2}`.

If the product does not exist, `ProductExceptionAdvisor` catches `ProductNotFoundException` and returns
404 with `{"message": "Product with 99 not found"}` instead of a 500 Internal Server Error.

## Why does ProductRepository work although it is empty?

`ProductRepository` is an interface that extends `JpaRepository<Product, Long>`. `JpaRepository` (through
`ListCrudRepository`, `CrudRepository` and others) already declares `save`, `findById`, `findAll`, `deleteById` and more,
so `ProductService` compiles because those methods are inherited from the parent interfaces.
At startup, Spring Data JPA finds the interface and creates a proxy class that implements it. That proxy
delegates to `SimpleJpaRepository`, which uses Hibernate (`EntityManager`) to run the SQL. Spring then injects this
bean into `ProductService`, so we never write the implementation ourselves.

## How to run

Run `Project2ArtemMatyrinApplication` in IntelliJ IDEA (or `./mvnw spring-boot:run`) and open:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 console: http://localhost:8080/console (JDBC URL: `jdbc:h2:mem:testdb`, user `sa`, empty password)

## Screenshots

![POST in Postman](screenshots/post.png)

![Swagger UI](screenshots/swagger.png)

![api-docs](screenshots/api-docs.png)

![GET by id](screenshots/get.png)

![404 not found](screenshots/not-found.png)

![PUT update](screenshots/put.png)

![GET all](screenshots/get-all.png)

![DELETE](screenshots/delete.png)

![H2 table](screenshots/h2-table.png)

![H2 SELECT](screenshots/h2-select.png)
