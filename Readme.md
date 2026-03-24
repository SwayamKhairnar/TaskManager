📌 Task Manager Backend System
🚀 Project Overview

This is a Task Manager Backend System built using Spring Boot, designed to simulate a real-world production-grade backend.

The system manages users and their tasks while following clean architecture principles, DTO-based design, and robust validation + exception handling.

This project is aligned with preparing for backend developer roles and mastering Spring Boot ecosystem fundamentals.

🎯 Project Objectives
Build a scalable backend architecture
Implement JPA/Hibernate relationships
Design clean and RESTful APIs
Apply DTO pattern (Request/Response separation)
Implement centralized exception handling
Ensure robust validation
Introduce role-based design (USER / ADMIN)
Follow industry-level coding practices
🚀 Current Progress (Updated)
✅ Entities

User Entity

id
name
email (unique)
password
role

Task Entity

id
title
description
status
createdAt

✔️ Proper mapping:

One-to-Many → User → Tasks
Many-to-One → Task → User
✅ DTO Architecture (NEW 🔥)

Implemented separation of concerns using DTOs:

User DTOs

UserRequestDTO
UserResponseDTO

Task DTOs

TaskRequestDTO
TaskResponseDTO

✔️ Prevents exposing internal entity structure
✔️ Cleaner API contracts
✔️ Industry-standard practice

✅ Database Integration
PostgreSQL configured
Hibernate used for ORM
Auto schema generation enabled

Tables:

users
tasks
✅ APIs Implemented
👤 User APIs
Create User
Get User
📋 Task APIs
Create Task (linked to user)
Get Tasks by User
Update Task
✅ Delete Task (recently added)
✅ Controller Layer
REST endpoints implemented using @RestController
Proper request/response mapping via DTOs
Clean and structured API responses
✅ Validation (Enhanced ✅)
Input validation using annotations (@Valid, @NotNull, etc.)
Applied at DTO level
Prevents invalid data from reaching service layer
✅ Global Exception Handling (NEW 🔥)

Implemented centralized error handling using:

@RestControllerAdvice

Handled Exceptions:

Validation errors
Data integrity violations (e.g., duplicate email)
Generic server errors

✔️ Structured error response format:

{
"timestamp": "...",
"status": 400,
"error": "Validation Failed",
"message": "...",
"path": "..."
}


🛠️ Tech Stack
Java
Spring Boot
Spring Data JPA (Hibernate)
PostgreSQL
Lombok
Jakarta Validation


🗂️ Project Structure
src/main/java



├── entity        → JPA Entities (User, Task)
├── dto           → Request & Response DTOs
├── repository    → Data Access Layer
├── service       → Business Logic
├── controller    → REST APIs
├── exception     → Global Exception Handling



🔗 Core Architecture
Controller → Service → Repository → Database
↘ DTO Layer ↙

✔️ Clean separation of concerns
✔️ Scalable and maintainable structure

📊 Entity Relationship
User (1) -------- (Many) Task
One user can have multiple tasks
Each task belongs to one user
⚙️ Database Setup
1. Create Database
   CREATE DATABASE task_manager;
2. Configure application.properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/task_manager
   spring.datasource.username=---
   spring.datasource.password=---

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
📌 Key Learnings So Far
DTO-based API design
Exception handling strategies
Validation flow in Spring Boot
JPA relationship mapping
Layered architecture (Controller → Service → Repository)
🔮 Future Enhancements
🔐 Spring Security + JWT Authentication
🔑 Role-based authorization (ADMIN features)
📄 Pagination & Sorting APIs
🔍 Search & filtering tasks
📊 Logging & monitoring
📦 Dockerization & deployment