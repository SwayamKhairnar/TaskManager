# Task Manager — Complete and Polish Existing Spring Boot Project

You are working on my existing **Task Manager** project.

The backend was built by me while learning **Java + Spring Boot**, and it is already partially implemented. It is currently on GitHub, but it is not completely finished.

Your job is to take the **existing project**, understand what is already implemented, finish the incomplete parts, build a simple frontend, test everything, and leave the repository in a polished state that I can showcase on my GitHub and mention on my resume.

## IMPORTANT PROJECT GOAL

This is a **beginner/intermediate portfolio project**, not a production SaaS application.

The final project should feel like:

> "A student/developer learned Spring Boot and built a complete Task Manager application demonstrating authentication, REST APIs, database integration, validation, security, and a simple frontend."

Do NOT over-engineer it.

Do NOT introduce unnecessary technologies just to make the project look impressive.

Do NOT turn it into a complex enterprise application.

The final result should be:

- complete
- functional
- clean
- understandable
- visually decent
- easy to demonstrate
- easy for me to explain in an interview
- appropriate for a beginner Spring Boot portfolio project

---

# PHASE 1 — INSPECT THE EXISTING PROJECT FIRST

Before changing anything, thoroughly inspect the entire repository.

Understand:

- current Spring Boot version
- Java version
- Maven configuration
- package structure
- controllers
- services
- repositories
- entities
- DTOs
- security configuration
- JWT implementation
- filters
- exception handling
- validation
- Swagger/OpenAPI configuration
- database configuration
- application properties/yaml
- existing tests
- current API behavior
- incomplete TODOs
- broken or partially implemented functionality
- frontend, if anything already exists

Do NOT immediately rewrite existing code.

First determine:

1. What is already working?
2. What is partially implemented?
3. What is broken?
4. What is missing?
5. What should be improved?
6. What should remain unchanged?

Prefer **incremental improvement** over rewriting working code.

After inspection, create an internal implementation plan and then execute it.

---

# PHASE 2 — FINISH AND POLISH THE BACKEND

The existing backend is the main learning component of this project.

Preserve the existing architecture wherever reasonable:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database

DTOs for API communication
Security layer for authentication/authorization
Exception layer for centralized error handling
```

## Authentication

Make sure the following work correctly:

### Register

```http
POST /auth/register
```

A user should be able to register with appropriate validation.

At minimum:

- name/username
- email
- password

Passwords must NEVER be stored as plain text.

Use the existing Spring Security password encoder approach if already implemented.

### Login

```http
POST /auth/login
```

Successful login should return a JWT.

The JWT authentication flow should work correctly with protected endpoints.

Make sure:

```http
Authorization: Bearer <token>
```

works correctly.

---

# PHASE 3 — USER AUTHORIZATION

A user should only be able to access and modify their own tasks.

For example:

User A must NOT be able to:

- view User B's tasks
- update User B's task
- delete User B's task

Do not rely only on the frontend for this.

Authorization must be enforced in the backend.

---

# PHASE 4 — TASK MANAGEMENT

The Task entity should represent a realistic but simple task.

Use fields such as:

- id
- title
- description
- status
- priority
- dueDate
- createdAt
- updatedAt
- user/owner

Do not add unnecessary fields.

## Suggested task status

```text
TODO
IN_PROGRESS
COMPLETED
```

## Suggested priority

```text
LOW
MEDIUM
HIGH
```

Use enums where appropriate.

---

# PHASE 5 — TASK CRUD

Make sure these operations work properly.

### Create

```http
POST /tasks
```

### Get tasks

```http
GET /tasks
```

Support pagination and sorting.

Example:

```http
GET /tasks?page=0&size=5&sort=createdAt,desc
```

### Get single task

If appropriate for the current API design:

```http
GET /tasks/{id}
```

### Update

```http
PUT /tasks/{id}
```

### Delete

```http
DELETE /tasks/{id}
```

All task endpoints should require authentication.

---

# PHASE 6 — ADD SIMPLE FILTERING / SEARCH

The README currently mentions filtering/search as a future enhancement.

Implement a **simple version** if it fits naturally into the current architecture.

For example:

```http
GET /tasks?status=TODO
```

and/or:

```http
GET /tasks?priority=HIGH
```

and optionally title search:

```http
GET /tasks?search=project
```

Do not build a complicated search engine.

Simple Spring Data JPA queries/specifications are enough.

---

# PHASE 7 — VALIDATION

Make sure API input validation is properly implemented.

Examples:

- title should not be blank
- title should have a reasonable maximum length
- description should have a reasonable maximum length
- email should be valid
- password should satisfy reasonable minimum requirements
- due date should be validated where appropriate

Use:

```java
jakarta.validation
```

and annotations such as:

```java
@NotBlank
@NotNull
@Email
@Size
```

where appropriate.

---

# PHASE 8 — GLOBAL EXCEPTION HANDLING

Make sure the project has proper centralized exception handling.

Handle common cases such as:

- invalid request
- validation failure
- resource not found
- unauthorized access
- duplicate email/user
- invalid credentials
- malformed request

Return clean JSON error responses.

For example:

```json
{
  "timestamp": "...",
  "status": 404,
  "message": "Task not found"
}
```

Do not expose stack traces or unnecessary internal information to the client.

---

# PHASE 9 — DATABASE

Keep PostgreSQL as the database unless the existing project has a compelling reason to change.

Make sure:

- entities are correctly mapped
- relationships are correct
- tables are created correctly
- task ownership works
- timestamps work
- application starts cleanly with a configured PostgreSQL database

Do not introduce another database just for convenience.

---

# PHASE 10 — API DOCUMENTATION

Keep Swagger/OpenAPI.

Make sure the Swagger documentation accurately reflects the final API.

Document:

- authentication endpoints
- task endpoints
- request/response DTOs
- important parameters
- authentication requirements

If practical, configure the JWT Bearer authentication scheme so that the Swagger UI can be used conveniently.

The final README should explain how to use Swagger.

---

# PHASE 11 — TESTING

Do not aim for 100% enterprise-level test coverage.

However, the important backend functionality should have reasonable tests.

At minimum, test important behavior such as:

- user registration
- login
- password encoding/authentication
- creating a task
- retrieving tasks
- updating a task
- deleting a task
- unauthorized access
- user cannot access another user's task
- validation failures

Use the testing stack already appropriate for the Spring Boot version.

Do not create meaningless tests just to increase the test count.

---

# PHASE 12 — BUILD A SIMPLE FRONTEND

There is currently no finished frontend.

Build a simple frontend for the project.

Preferred stack:

```text
React
Vite
JavaScript or TypeScript
```

Use a simple styling solution.

Do not over-engineer the frontend.

The frontend exists primarily to demonstrate that the backend works as a complete application.

---

# FRONTEND PAGES

Implement approximately these screens:

## 1. Login

Fields:

- email
- password

Actions:

- Login
- link to Register

Display useful validation/error messages.

---

## 2. Register

Fields:

- name
- email
- password
- confirm password

Actions:

- Register
- link to Login

---

## 3. Dashboard

After login, show a simple dashboard containing:

- welcome/user information
- total tasks
- pending tasks
- in-progress tasks
- completed tasks

Do not create complicated analytics.

Simple cards are enough.

---

## 4. Task List

Show tasks in a clean layout.

Each task should display:

- title
- description
- status
- priority
- due date

Provide:

- pagination
- status filtering
- priority filtering
- search if supported by backend
- create task button
- edit button
- delete button

---

## 5. Create/Edit Task

Provide a simple form:

- title
- description
- status
- priority
- due date

Use the backend API rather than storing tasks only in frontend state.

---

# FRONTEND DESIGN

The UI should look clean and professional enough for a GitHub portfolio.

However, it should still look like a project built by a developer learning full-stack development.

Aim for:

- clean spacing
- readable typography
- simple navigation
- responsive layout
- sensible buttons
- clear forms
- status badges
- priority indicators
- useful empty states
- loading states
- error messages

Avoid:

- excessive animations
- glassmorphism everywhere
- overly complicated dashboards
- huge gradients
- unnecessary charts
- AI-generated-looking visual design
- excessive components
- unnecessary libraries

The UI should feel like a **normal Task Manager application**, not a startup landing page.

---

# API INTEGRATION

The frontend must communicate with the actual Spring Boot backend.

Do NOT mock the backend.

Implement:

- registration
- login
- JWT storage
- authenticated API requests
- task creation
- task retrieval
- task update
- task deletion
- filtering
- pagination

Handle expired/invalid authentication reasonably.

If using localStorage for JWT, keep the implementation simple and understandable.

Do not introduce complicated authentication infrastructure.

---

# PROJECT STRUCTURE

Keep the backend organized according to the existing architecture.

A reasonable structure is:

```text
backend/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── security/
├── config/
└── exception/
```

Frontend can have something similar to:

```text
frontend/
├── components/
├── pages/
├── services/
├── context/
├── hooks/
└── utils/
```

Do not create dozens of unnecessary abstractions.

---

# CODE QUALITY

While working on the project:

- remove obvious dead code
- remove debugging statements
- remove unused imports
- fix naming inconsistencies
- improve unclear method names
- keep methods reasonably small
- avoid unnecessary duplication
- keep DTOs where they are useful
- keep business logic inside services
- avoid putting business logic in controllers
- avoid exposing entities directly where DTOs are already being used
- keep configuration clean

Do not refactor working code just for the sake of refactoring.

---

# SECURITY

Make sure:

- passwords are hashed
- JWT validation works
- protected endpoints require authentication
- users can only access their own tasks
- sensitive information is not returned in API responses
- secrets are not hardcoded into source code

Do not commit real database passwords or JWT secrets.

If necessary, update configuration to use environment variables.

---

# CORS

Configure CORS appropriately for local frontend development.

The frontend should be able to communicate with the Spring Boot backend during development.

Keep the configuration simple.

Do not use:

```text
allow all origins
```

with credentials in an unsafe combination.

---

# ERROR / LOADING / EMPTY STATES

The frontend should handle:

- loading tasks
- empty task list
- API errors
- invalid login
- failed registration
- failed task creation
- failed update
- failed deletion

The user should receive understandable messages.

---

# README

The current README says:

> Backend complete → Next goal: Build frontend UI

This must be updated once the project is finished.

Rewrite the README so that it presents the project as a completed full-stack Task Manager application.

Include:

## Overview

Briefly explain what the project does.

## Features

Mention the actual implemented features only.

For example:

- JWT authentication
- user registration/login
- secure task management
- task CRUD
- task status and priority
- pagination
- sorting
- filtering/search
- validation
- global exception handling
- PostgreSQL
- Swagger/OpenAPI
- React frontend

Do NOT claim features that were not actually implemented.

## Tech Stack

Clearly list:

### Backend

- Java
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA / Hibernate
- PostgreSQL
- Swagger/OpenAPI
- Lombok

### Frontend

- React
- Vite
- chosen styling solution

## Architecture

Explain the backend architecture simply.

## Project Structure

Show the important folders.

## Authentication Flow

Explain:

```text
Register
   ↓
Login
   ↓
JWT
   ↓
Authorization Header
   ↓
Protected APIs
```

## API Endpoints

Document the final important endpoints.

## Setup

Explain:

1. Clone repository
2. Configure PostgreSQL
3. Configure environment variables
4. Start backend
5. Start frontend
6. Open application

Make the instructions actually work.

## Swagger

Explain where Swagger is available.

## Screenshots

Create a section where screenshots of the finished frontend can be added.

## Future Improvements

Keep this short.

Possible examples:

- Docker
- deployment
- email notifications
- advanced analytics

Do not claim these are implemented.

---

# ENVIRONMENT CONFIGURATION

Do not commit secrets.

If the project currently has hardcoded credentials/secrets, clean this up.

Provide something like:

```text
.env.example
```

or appropriate Spring configuration examples.

Do not make the setup unnecessarily complicated.

The project should remain easy for someone reviewing the GitHub repository to understand.

---

# GITHUB READINESS

Before declaring the project finished, inspect the repository for:

- unnecessary files
- IDE files
- build artifacts
- node_modules
- target/
- logs
- local database files
- secrets
- passwords
- JWT secrets
- temporary files

Create/update `.gitignore` appropriately for both backend and frontend.

Do not delete important source files.

---

# FINAL VERIFICATION

Before finishing, actually verify the application.

Backend:

```text
mvn test
mvn clean package
```

Frontend:

```text
npm install
npm run build
```

Also run the application and verify the important user flow:

```text
Register
   ↓
Login
   ↓
Dashboard
   ↓
Create task
   ↓
View task
   ↓
Filter/search
   ↓
Edit task
   ↓
Mark completed
   ↓
Delete task
```

Also verify authorization:

```text
User A cannot access User B's task.
```

Fix issues discovered during testing.

---

# IMPORTANT SCOPE LIMIT

Do NOT add these unless they are absolutely necessary:

- Docker
- Kubernetes
- Redis
- Kafka
- microservices
- WebSockets
- AI features
- recommendation systems
- complicated analytics
- payment systems
- email infrastructure
- cloud deployment
- complex role/permission systems
- unnecessary design patterns

These are intentionally outside the scope of this project.

The goal is **quality over quantity**.

---

# FINAL QUALITY BAR

When finished, I should be able to put this project on my resume and say:

> "I built a full-stack Task Manager application using Spring Boot, Spring Security, JWT, PostgreSQL and React. I implemented secure authentication, REST APIs, task CRUD operations, validation, pagination, filtering, exception handling and a simple frontend."

The project should be good enough that if an interviewer opens the GitHub repository, they see:

1. A complete working application
2. Clean Spring Boot architecture
3. Proper authentication/security
4. Database integration
5. REST API design
6. Validation and exception handling
7. A functional frontend
8. Good documentation
9. Reasonable testing
10. No obvious unfinished sections

Most importantly:

**Keep the implementation understandable.**

I want to be able to personally explain every major part of this project in an interview. Do not hide complexity behind unnecessary libraries or generate an architecture that is far beyond what a beginner Spring Boot developer would reasonably build.

Start by inspecting the existing repository and understanding what is already there. Then implement the project incrementally according to the scope above.