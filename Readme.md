# 📝 Task Manager Backend (Spring Boot)

## 📌 Project Overview

This project is a **Task Manager Backend System** built using **Spring Boot**.
It is designed to simulate a real-world backend application with **user management, task tracking, and role-based access control**.

The goal of this project is to **build production-level backend skills**, including proper architecture, database design, and API development.

---

## 🎯 Project Objectives

* Build a scalable backend using **Spring Boot**
* Implement proper **Entity Relationships (JPA/Hibernate)**
* Design clean **REST APIs**
* Apply **validation at controller level**
* Introduce **role-based system (USER / ADMIN)**
* Learn **DTO architecture (separation of concerns)**
* Prepare for **real-world backend + interviews**

---

## 🚀 Current Progress (Completed So Far)

### ✅ Entities

* `User` entity with:

    * id, name, email, password, role
* `Task` entity with:

    * id, title, description, status, createdAt
* Proper **One-to-Many / Many-to-One relationship**

---

### ✅ Database Integration

* PostgreSQL configured
* Hibernate used for schema generation
* Tables auto-created:

    * `users`
    * `tasks`

---

### ✅ APIs Implemented

#### 👤 User APIs

* Create User
* Fetch User

#### 📋 Task APIs

* Create Task (linked to user)
* Get Tasks by User
* Update Task
* Delete Task

---

### ✅ Controller Layer

* REST endpoints created for User and Task
* Proper request handling using `@RestController`

---

### ✅ Validation

* Input validation handled at controller level
* Prevents invalid data from reaching database layer

---

## 🛠️ Tech Stack

* **Java**
* **Spring Boot**
* **Spring Data JPA (Hibernate)**
* **PostgreSQL**
* **Lombok**

---

## 🗂️ Project Structure

```id="p6uxz6"
src/main/java
 ├── entity        → JPA entities (User, Task)
 ├── repository    → Database access layer
 ├── service       → Business logic
 ├── controller    → REST APIs
```

---

## 🔗 Core Architecture

```id="q9ekhm"
Controller → Service → Repository → Database
```

---

## 📊 Entity Relationship

```id="j4g0df"
User (1) -------- (Many) Task
```

* One user can have multiple tasks
* Each task belongs to one user

---

## ⚙️ Database Setup

1. Create PostgreSQL database:

```sql id="5ucd3n"
CREATE DATABASE task_manager;
```

2. Configure `application.properties`:

```id="m44a6c"
sp
```
