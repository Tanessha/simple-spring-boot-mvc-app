# Simple Spring Boot MVC Application

This is a small task manager built for a basic Spring Boot MVC assignment. It uses:

- Spring Boot
- Spring MVC controllers
- Thymeleaf templates
- A service layer
- Simple in-memory storage
- Bean validation

## Workflow

The application supports a complete task workflow:

1. View all tasks.
2. Add a new task.
3. View task details.
4. Edit an existing task.
5. Mark a task as completed.
6. Delete a task.

## Project Structure

```text
src/main/java/com/example/simplemvc
├── controller/TaskController.java
├── model/Task.java
├── model/TaskStatus.java
├── service/TaskService.java
└── SimpleMvcApplication.java
```

Templates are in `src/main/resources/templates/tasks`, and the stylesheet is in
`src/main/resources/static/css/styles.css`.

## Run

Make sure Maven and Java 17 or newer are installed, then run:

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080
```

## Test

```bash
mvn test
```
