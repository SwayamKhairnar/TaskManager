# 📋 Full-Stack Task Manager

A complete, production-ready full-stack **Task Manager Application** built with **Spring Boot** on the backend and **React (Vite)** on the frontend. It features secure stateless JWT authentication, role-based task ownership, full task CRUD, priority and status management, multi-criteria filtering, search, pagination, database migrations with Flyway, centralized exception handling, and interactive OpenAPI (Swagger) documentation.

---

## 🚀 Key Features

### 🔐 Security & Authentication
- **Stateless JWT Authentication**: Secure signup and login flow returning HMAC-SHA256 signed tokens.
- **BCrypt Password Hashing**: Passwords are securely hashed before persisting to the database.
- **User Task Ownership & Isolation**: Strict authorization ensures users can only view, edit, or delete their own tasks.
- **Protected REST APIs**: Secured with custom `JwtFilter` and Spring Security filter chains.

### 📋 Task Management (CRUD)
- **Task Creation & Updates**: Assign task title, detailed description, priority, status, and due dates.
- **Status Tracking**: Progress workflow with `TODO`, `IN_PROGRESS`, and `COMPLETED` states.
- **Priority Levels**: Categorize tasks into `LOW`, `MEDIUM`, and `HIGH` priority.
- **Due Date Scheduling**: Set and track due dates for time-sensitive tasks.
- **Soft Deletion**: Safely delete tasks using Hibernate soft-delete mechanism (`deleted` flag and timestamp) without data loss.

### 🔍 Search, Filtering & Pagination
- **Keyword Search**: Search tasks across titles and descriptions.
- **Multi-Criteria Filtering**: Filter tasks by status and priority simultaneously.
- **Pagination & Dynamic Sorting**: Browse large task lists with customizable page size and sorting (by creation date, due date, or title).
- **Dashboard Metrics**: Instant task summary counts (Total, To Do, In Progress, Completed, High Priority).

### 💻 Modern React Frontend
- **Clean Responsive UI**: Fast, modern interface built with React and Vite.
- **Interactive Dashboard**: Metric summary cards with one-click filter triggers.
- **Task Management Modals**: User-friendly create, edit, and delete confirmation dialogs.
- **Persistent Auth State**: Smooth session management with automatic token attachment and expiration handling.

### 🛡️ Architecture & Code Quality
- **Layered Architecture**: Strict separation of concerns (Controller → Service → Repository → Database with DTOs).
- **Validation**: Declarative input validation via `jakarta.validation` (`@NotBlank`, `@Email`, `@Size`).
- **Centralized Exception Handling**: Global `@RestControllerAdvice` returning standardized JSON error payloads.
- **Flyway Migrations**: Version-controlled SQL database schema migrations.
- **Comprehensive Testing**: Unit and integration test suite using JUnit 5, Mockito, MockMvc, and in-memory H2 database.

---

## 🛠️ Tech Stack

### Backend
- **Java 21**
- **Spring Boot 3.2.5**
- **Spring Security 6** (Stateless JWT Filter Chain)
- **JJWT 0.11.5** (JSON Web Token)
- **Spring Data JPA & Hibernate 6**
- **Flyway** (Database Schema Migrations)
- **PostgreSQL** (Production/Local Database)
- **H2 Database** (Isolated Test Database)
- **SpringDoc OpenAPI 2.6.0** (Swagger UI)
- **Maven**

### Frontend
- **React 19**
- **Vite 8**
- **Lucide React** (Icons)
- **Modern CSS3** (Responsive Layouts, Custom Properties)

---

## 🧱 Architecture & Flow

### Backend Layered Architecture
```text
Client (React / Swagger / Postman)
               │
      [ JWT Auth Filter ]
               │
          Controller  (REST Endpoints, DTO Validation)
               │
            Service   (Business Logic, Authorization Check)
               │
          Repository  (Spring Data JPA / Specifications)
               │
           Database   (PostgreSQL / Flyway Migrations)
```

### Authentication Flow
```text
1. POST /auth/register ───► Creates user (BCrypt hashed) ───► Returns JWT & User Info
2. POST /auth/login    ───► Validates credentials        ───► Returns JWT & User Info
3. Protected Requests  ───► Header: "Authorization: Bearer <token>"
```

---

## 🗂️ Project Structure

```text
TaskManager/
├── src/
│   ├── main/
│   │   ├── java/com/swayam/taskmanager/
│   │   │   ├── TaskManagerApplication.java
│   │   │   ├── config/          # SecurityConfig (CORS, JWT), SwaggerConfig
│   │   │   ├── controller/      # AuthController, TaskController, UserController
│   │   │   ├── dto/             # Request & Response DTOs, PageResponse
│   │   │   ├── entity/          # Task & User JPA Entities
│   │   │   ├── exception/       # GlobalExceptionHandler, Custom Exceptions
│   │   │   ├── repository/      # TaskRepo (JpaSpecificationExecutor), UserRepo
│   │   │   ├── security/        # JwtFilter, JwtUtil, CustomUserDetailService
│   │   │   └── services/        # TaskService, UserService
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/migration/    # Flyway SQL migrations (V1, V2, V3)
│   └── test/                    # TaskServiceTest, AuthControllerTest, TaskIntegrationTest
├── frontend/
│   ├── src/
│   │   ├── components/          # Navbar, StatsCards, FilterBar, TaskList, TaskCard, Modals
│   │   ├── context/             # AuthContext (User state, login, register, logout)
│   │   ├── pages/               # LoginPage, RegisterPage, DashboardPage
│   │   ├── services/            # api.js (Fetch client with JWT interceptor)
│   │   ├── App.jsx
│   │   ├── index.css
│   │   └── main.jsx
│   ├── package.json
│   └── vite.config.js
├── .env.example
├── pom.xml
└── Readme.md
```

---

## 🔗 REST API Endpoints

### 🔐 Authentication (`/auth`)
| Method | Endpoint | Description | Auth Required |
| :--- | :--- | :--- | :---: |
| `POST` | `/auth/register` | Register a new user account | ❌ |
| `POST` | `/auth/login` | Authenticate and obtain JWT token | ❌ |
| `GET` | `/auth/me` | Get profile of current logged-in user | ✅ |

### 📋 Tasks (`/tasks`)
| Method | Endpoint | Description | Auth Required |
| :--- | :--- | :--- | :---: |
| `GET` | `/tasks` | Get paginated tasks with search & filters (`?status=&priority=&search=&page=&size=&sort=`) | ✅ |
| `GET` | `/tasks/stats` | Get task counts summary for dashboard | ✅ |
| `GET` | `/tasks/{id}` | Get single task details by ID | ✅ |
| `POST` | `/tasks` | Create a new task | ✅ |
| `PUT` | `/tasks/{id}` | Update an existing task | ✅ |
| `DELETE` | `/tasks/{id}` | Soft-delete a task | ✅ |

### 👤 Users (`/users`)
| Method | Endpoint | Description | Auth Required |
| :--- | :--- | :--- | :---: |
| `GET` | `/users` | List all users (Admin) | ✅ |
| `GET` | `/users/{id}` | Get user by ID | ✅ |

---

## ⚙️ Getting Started

### Prerequisites
- **Java 21** or later
- **Node.js 18+** and **npm**
- **PostgreSQL** database (or Docker container)

---

### 1. Database Setup
Create a PostgreSQL database named `task_manager`:
```sql
CREATE DATABASE task_manager;
```

---

### 2. Configure Environment Variables
You can copy `.env.example` or configure `src/main/resources/application.properties`:
```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/task_manager
spring.datasource.username=postgres
spring.datasource.password=your_password

# JWT
app.jwt.secret=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
app.jwt.expiration-ms=86400000

# CORS
app.cors.allowed-origins=http://localhost:5173,http://localhost:3000
```

---

### 3. Run Backend (Spring Boot)
Run the backend with Maven wrapper:
```bash
./mvnw spring-boot:run
```
The backend will start at `http://localhost:8080`.
Flyway will automatically execute migrations and create tables and indexes.

---

### 4. Run Frontend (React + Vite)
In a new terminal:
```bash
cd frontend
npm install
npm run dev
```
The frontend will start at `http://localhost:5173`. Open your browser and navigate to `http://localhost:5173`.

---

## 📘 Interactive API Documentation (Swagger)

Once the backend is running, open the Swagger UI in your browser:
```text
http://localhost:8080/swagger-ui.html
```

To test protected endpoints in Swagger:
1. Register or Login via `/auth/register` or `/auth/login`.
2. Copy the `token` from the response.
3. Click the green **Authorize 🔒** button at the top right of the Swagger page.
4. Enter the token in the value input and click **Authorize**.

---

## 🧪 Running Tests

Run the full automated test suite (Unit tests + MockMvc Integration tests with in-memory H2):
```bash
./mvnw test
```

Build the production JAR package:
```bash
./mvnw clean package
```

Build the frontend production bundle:
```bash
cd frontend
npm run build
```

---

## 🔮 Future Enhancements
- 🐳 Containerization with Docker & Docker Compose.
- 📧 Email notifications and reminders for upcoming due dates.
- 🏷️ Custom user-defined tags and categories for tasks.
- 📊 Advanced productivity analytics and charts.
