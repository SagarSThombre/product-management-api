# Product Management API (Spring Boot) 

A RESTful Product Management backend built using **Java 17+**, **Spring Boot**, **Spring Data JPA (Hibernate)**, **MySQL**, **Spring Security (JWT + Refresh Token)**, **Swagger/OpenAPI**, and **JUnit (H2 for tests)**.


---

## Features Implemented

* Product CRUD APIs (`/api/v1/products`)
* Item APIs under Product
* JWT Authentication (Access Token)
* Refresh Token Flow
* Role-Based Authorization
* Input Validation (Jakarta Validation)
* Standard JSON Error Response
* Pagination Support
* Swagger/OpenAPI Documentation
* Unit Testing using H2 Database
* Dockerfile Included (Optional)

---

##  Tech Stack

* Java 17+
* Spring Boot 3.x
* Spring Data JPA (Hibernate)
* MySQL
* Spring Security + JWT + Refresh Token
* Swagger / OpenAPI
* JUnit 5 + Mockito
* H2 Database (Testing)

---

##  How to Run Project Locally (MySQL)

### 1️⃣ Create Database

Run in MySQL:

```sql
CREATE DATABASE productdb;
```

If schema errors occur:

```sql
DROP DATABASE productdb;
CREATE DATABASE productdb;
```

---

### 2️⃣ Configure Database

Open:

```
src/main/resources/application.properties
```

Update:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/productdb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Run Application

```bash
mvn clean spring-boot:run
```

Application URLs:

```
http://localhost:8080
http://localhost:8080/swagger-ui/index.html
```

---

##  Run Tests (H2 Database)

```bash
mvn test
```

Uses `application-test.properties`.

---

##  Authentication Flow (IMPORTANT)

All `/api/v1/products/**` endpoints are secured.

---

###  Step 1 — Register User

POST `/api/v1/auth/register`

```json
{
  "username": "admin",
  "password": "1234",
  "role": "ADMIN"
}
```

---

###  Step 2 — Login (Get Tokens)

POST `/api/v1/auth/login`

```json
{
  "username": "admin",
  "password": "1234"
}
```

Response:

```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiJ9....",
  "refreshToken": "xxxxxxxx-xxxx"
}
```

---

###  Step 3 — Authorize Swagger

Click **Authorize ** button in Swagger and paste:

```
Bearer <ACCESS_TOKEN>
```

Now protected APIs will work.

---

###  Step 4 — Refresh Token

POST `/api/v1/auth/refresh`

```json
{
  "refreshToken": "xxxxxxxx"
}
```

Returns a new access token.

---

##  Product APIs

### Create Product

POST `/api/v1/products`

```json
{
  "productName": "Laptop"
}
```

---

### Get Product By ID

GET `/api/v1/products/{id}`

---

### List Products (Pagination)

GET `/api/v1/products?page=0&size=5`

---

### Update Product

PUT `/api/v1/products/{id}`

---

### Delete Product

DELETE `/api/v1/products/{id}`

---

##  Item APIs

### Create Item Under Product

POST `/api/v1/products/{id}/items`

```json
{
  "quantity": 2
}
```

---

### Get Items Of Product

GET `/api/v1/products/{id}/items`

---

##  403 Error Solution

If Swagger shows **403 Forbidden**:

1. Login first
2. Copy accessToken
3. Click Authorize
4. Paste:

```
<token>
```

---

##  Docker

Dockerfile and docker-compose.yml are included.

Docker Desktop is optional — project runs fully using local MySQL.

---

##  Project Structure

```
controller/   → REST APIs
service/      → Business Logic
repository/   → Database Layer
entity/       → JPA Entities
dto/          → Request/Response Models
config/       → Security Config
util/         → JWT Filter & JWT Util
exception/    → Global Error Handling
```

---

##  Author

**Sagar Thombare**
