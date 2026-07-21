# Warehouse Management System

Mini Project Spring Boot Microservices.

## Features

- Product Management (CRUD)
- Category Management (CRUD)
- Stock In
- Stock Out
- Dashboard
- Product Analytics
- Product Ranking

---

## Technology

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker
- Docker Compose
- Swagger
- RestClient

---

## Architecture

```
                +----------------+
                |     Client     |
                +--------+-------+
                         |
          +--------------+--------------+
          |                             |
+---------v---------+         +---------v---------+
| Product Service   | <------ | Stock Service     |
| Port : 8081       |         | Port : 8082       |
+---------+---------+         +---------+---------+
          |                             |
          +--------------+--------------+
                         |
                 PostgreSQL (Docker)
```

---

## Run Project

Build dan jalankan seluruh service:

```bash
docker compose up --build
```

---

## Swagger

### Product Service

http://localhost:8081/swagger-ui/index.html

### Stock Service

http://localhost:8082/swagger-ui/index.html

---

## API

### Product

- Create Product
- Update Product
- Delete Product
- Get Product
- Search Product
- Dashboard
- Analytics
- Ranking

### Stock

- Stock In
- Stock Out
- Stock History

---

## Requirement

✔ Spring IoC

✔ Java Stream

✔ Intermediate Native SQL

✔ Containerization (Docker)

✔ Microservices

---

## Author

Farhan Farras Salim