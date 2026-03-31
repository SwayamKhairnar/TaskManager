# 📌 Task Manager Backend API

## 🚀 Overview

A production-style **Task Manager Backend** built with **Spring Boot**, implementing secure authentication, task management, and clean architecture principles.

This project demonstrates real-world backend development concepts including **JWT authentication, REST APIs, validation, pagination, and exception handling**.

---

## ✨ Features

* 🔐 JWT-based Authentication (Login/Register)
* 👤 User Management
* 📋 Task CRUD Operations
* 🔒 Secure APIs using Spring Security
* 📄 Pagination & Sorting
* ✅ Input Validation
* ⚠️ Global Exception Handling
* 📘 Swagger API Documentation

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA (Hibernate)
* PostgreSQL
* Swagger (OpenAPI)
* Lombok

---

## 🧱 Architecture

```
Controller → Service → Repository → Database
                ↘ DTO Layer ↙
```

✔ Clean separation of concerns
✔ Scalable and maintainable

---

## 🗂️ Project Structure

```
├── controller    → REST APIs
├── service       → Business logic
├── repository    → Data access layer
├── entity        → JPA entities
├── dto           → Request/Response DTOs
├── security      → JWT & filters
├── config        → Security & Swagger config
├── exception     → Global exception handling
```

---

## 🔗 API Highlights

### 🔐 Auth APIs

* `POST /auth/register` → Register user
* `POST /auth/login` → Get JWT token

### 📋 Task APIs (Protected)

* `POST /tasks` → Create task
* `GET /tasks` → Get tasks (pagination supported)
* `PUT /tasks/{id}` → Update task
* `DELETE /tasks/{id}` → Delete task

---

## 🔐 Authentication Flow

```
Login → Receive JWT → Send in Authorization header → Access protected APIs
```

Header format:

```
Authorization: Bearer <token>
```

---

## 📄 Pagination Example

```
GET /tasks?page=0&size=5&sort=createdAt,desc
```

---

## ⚙️ Setup & Run

### 1. Clone repo

```
git clone <your-repo-link>
```

### 2. Configure database

```
spring.datasource.url=jdbc:postgresql://localhost:5432/task_manager
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run application

```
mvn spring-boot:run
```

---

## 📘 Swagger UI

```
http://localhost:8080/swagger-ui.html
```

Use **Authorize 🔒** and enter:

```
Bearer <your_token>
```

---

## 🎯 Key Learnings

* JWT authentication flow & filters
* Spring Security integration
* DTO-based API design
* Pagination & sorting
* Exception handling & validation
* Clean layered architecture

---

## 🚀 Future Enhancements

* 🌐 Frontend UI (React / Angular)
* 🔍 Task filtering & search
* 📊 Dashboard & analytics
* 🐳 Docker deployment

---

## ⭐ Project Status

✔ Backend complete
➡ Next goal: **Build frontend UI for full-stack application**
