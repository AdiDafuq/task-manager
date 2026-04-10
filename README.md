# Task Manager — Spring Boot + Java

A full-stack Task Manager app built with **Spring Boot** (backend) and **plain HTML/CSS/JS** (frontend).

---

## Project Structure

```
task-manager-java/
├── backend/                        # Spring Boot REST API
│   ├── pom.xml
│   └── src/main/java/com/taskmanager/
│       ├── TaskManagerApplication.java
│       ├── controller/
│       │   ├── TaskController.java       # REST endpoints
│       │   └── GlobalExceptionHandler.java
│       ├── service/
│       │   └── TaskService.java          # Business logic
│       ├── repository/
│       │   └── TaskRepository.java       # In-memory storage
│       └── model/
│           ├── Task.java                 # Task data model
│           ├── TaskRequest.java          # Request DTO
│           └── ApiResponse.java          # Response wrapper
└── frontend/
    └── index.html                        # Single-page UI
```

---

## Requirements

- Java 17+
- Maven 3.8+
- A modern browser

---

## How to Run

### 1. Start the Backend

```bash
cd backend
mvn spring-boot:run
```

The API will start at: `http://localhost:8080`

### 2. Open the Frontend

Just open `frontend/index.html` directly in your browser — no server needed.

---

## API Endpoints

| Method | Endpoint        | Description             |
|--------|-----------------|-------------------------|
| GET    | /tasks          | Get all tasks           |
| GET    | /tasks?filter=completed  | Filter completed  |
| GET    | /tasks?filter=incomplete | Filter incomplete |
| POST   | /tasks          | Create a new task       |
| PATCH  | /tasks/:id      | Update title/status     |
| DELETE | /tasks/:id      | Delete a task           |

### Example Requests

```bash
# Get all tasks
curl http://localhost:8080/tasks

# Create a task
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "My new task"}'

# Mark as completed
curl -X PATCH http://localhost:8080/tasks/{id} \
  -H "Content-Type: application/json" \
  -d '{"completed": true}'

# Update title
curl -X PATCH http://localhost:8080/tasks/{id} \
  -H "Content-Type: application/json" \
  -d '{"title": "Updated title"}'

# Delete
curl -X DELETE http://localhost:8080/tasks/{id}
```

---

## Features

**Core**
- View all tasks
- Add a new task
- Mark task as completed / incomplete
- Delete a task
- Loading and error states

**Bonus**
- Filter by completed / incomplete
- Edit existing task title (inline)
- 3 sample tasks pre-loaded on startup

---

## Assumptions & Trade-offs

- **In-memory storage**: Tasks are stored in a `ConcurrentHashMap`. They reset on server restart. This is intentional — the assignment allows it and keeps the solution simple.
- **No database**: Adding JPA/H2 was skipped to stay within the 1–2 hour scope.
- **Single HTML file frontend**: Kept simple and dependency-free. No build step needed.
- **CORS open to all origins**: Fine for a local dev assignment, would be restricted in production.
- **No authentication**: Out of scope for this exercise.
