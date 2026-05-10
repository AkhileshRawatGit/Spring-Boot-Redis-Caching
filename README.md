# Notes Caching API

A simple CRUD-based Notes API built using Spring Boot, MySQL, and Redis to understand caching concepts and backend optimization techniques.

This project demonstrates how Redis caching improves API performance by reducing repeated database queries.

---

# Features

- Create Note
- Get Note by ID
- Delete Note
- Redis Caching using `@Cacheable`
- Cache Eviction using `@CacheEvict`
- MySQL Database Integration
- Spring Boot REST APIs

---

# Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Redis
- Docker
- Maven

---

# Project Structure

```text
src
 ├── controller
 │     └── NoteController.java
 │
 ├── service
 │     └── NoteService.java
 │
 ├── repository
 │     └── NoteRepository.java
 │
 ├── entity
 │     └── Note.java
 │
 └── CachingApplication.java
```

---

# Redis Caching Concept

Without caching:

```text
Client → Spring Boot → MySQL
```

With Redis caching:

```text
Client → Spring Boot → Redis Cache
                          ↓
                       MySQL
```

When data is requested for the first time:
- Spring Boot fetches data from MySQL
- stores it in Redis cache

Next requests:
- data is returned directly from Redis
- database query is skipped

This improves:
- response time
- scalability
- backend performance

---

# Cache Annotations Used

## Cacheable

```java
@Cacheable(value = "notes", key = "#id")
```

Stores fetched data in Redis.

---

## CachePut

```java
@CachePut(value = "notes", key = "#note.id")
```

Updates cache after updating data.

---

## CacheEvict

```java
@CacheEvict(value = "notes", key = "#id")
```

Removes stale cache after delete operation.

---

# API Endpoints

## Create Note

```http
POST /api/v1/post
```

### Request Body

```json
{
  "name":"Akhilesh",
  "email":"akhilesh@gmail.com",
  "address":"Rishikesh"
}
```

---

## Get Note By ID

```http
GET /api/v1/get/{id}
```

---


## Delete Note

```http
DELETE /api/v1/delete/{id}
```

---

# Redis Setup Using Docker

## Run Redis Container

```bash
docker run --name redis-container -p 6379:6379 redis
```

---

## Start Existing Container

```bash
docker start redis-container
```

---

## Open Redis CLI

```bash
docker exec -it redis-container redis-cli
```

---

## Check Stored Cache

```bash
KEYS *
```

Example output:

```text
notes::1
```

---

# Application Properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/redis
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update

spring.data.redis.host=localhost
spring.data.redis.port=6379
```

---

# How To Run

## Step 1

Start MySQL server.

---

## Step 2

Start Redis container.

```bash
docker start redis-container
```

---

## Step 3

Run Spring Boot application.

---

## Step 4

Test APIs using Postman.

---

# Learning Outcomes

This project helped in understanding:

- Redis basics
- Backend caching concepts
- Spring Cache annotations
- Cache optimization
- Redis + Spring Boot integration
- Database performance optimization

---

# Future Improvements

- JWT Authentication
- Redis TTL
- Pagination
- Docker Compose
- Redis JSON serialization
- Rate Limiting

---

# Author

Akhilesh Rawat
