# Project2ArtemMatyrin

My first REST API in Spring Boot (Exercise 16, Task 2).

It uses Spring Web, Spring Data JPA, H2 Database and Swagger.

## Endpoints

- `POST /api/v1/products` – create a product
- `GET /api/v1/products/{id}` – find a product by id
- `GET /api/v1/products` – find all products
- `PUT /api/v1/products/{id}` – update a product
- `DELETE /api/v1/products/{id}` – delete a product

If the product does not exist, the API returns 404 with a message.

## How to run

Run `Project2ArtemMatyrinApplication` and open:

- Swagger: http://localhost:8080/swagger-ui/index.html
- H2 console: http://localhost:8080/console (JDBC URL: `jdbc:h2:mem:testdb`)

## Why does the empty ProductRepository work?

`ProductRepository` extends `JpaRepository`, which already has `save`, `findById`, `findAll` and `deleteById`.
Spring Data JPA creates the implementation automatically when the app starts.

## Screenshots

![Swagger](screenshots/swagger.png)
![POST](screenshots/post.png)
![GET](screenshots/get.png)
![404](screenshots/not-found.png)
![PUT](screenshots/put.png)
![DELETE](screenshots/delete.png)
![GET all](screenshots/get-all.png)
![api-docs](screenshots/api-docs.png)
![H2 table](screenshots/h2-table.png)
![H2 select](screenshots/h2-select.png)
