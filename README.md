#  Product API - Java Backend Assignment

This project is a RESTful Product Management API built using **Java 17** and **Spring Boot** as part of a Java Backend Developer technical assignment.

---

# Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA (Hibernate)
- MySQL Database
- Spring Security (JWT + Refresh Token)
- Swagger / OpenAPI
- JUnit 5 (Integration Testing with H2)
- Docker & Docker Compose

---

#  Features

- Full CRUD APIs for Products
- Product ↔ Item relationship
- JWT Authentication
- Refresh Token Rotation
- Role-based Authorization (ADMIN / USER)
- Pagination Support
- Input Validation (Jakarta Validation)
- Global Exception Handling
- Integration Testing using H2 Database
- API Documentation using Swagger

---

# API Versioning

All APIs follow versioned structure:

```
/api/v1/
```

Example:

```
GET /api/v1/products
```

---

#  Project Architecture

Layered architecture is used:

- Controller Layer
- Service Layer
- Repository Layer
- Entity Models
- DTOs
- Security (JWT Filter + Config)
- Exception Handling

---

#  Running Tests

Tests use **H2 In-Memory Database**.

Run tests using:

```
mvn test
```

---

#  Run Application with Docker

## Step 1 — Build JAR

```
mvn clean package
```

## Step 2 — Run Containers

```
docker-compose up --build
```

Application will start at:

```
http://localhost:8080
```

Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

---

#  Security Implementation

- JWT Access Token
- Refresh Token stored in database
- Role-based Authorization
- Stateless session management
- Custom JWT Filter

---

#  Database

MySQL database is used with Docker container.

Tables:

- product
- item
- users
- refresh_token

---

#  API Documentation

Swagger UI available at:

```
http://localhost:8080/swagger-ui.html
```

---

#  How to Run Locally (Without Docker)

1. Configure MySQL in `application.properties`
2. Run:

```
mvn spring-boot:run
```

---

#  Author

Sagar Thombare  
