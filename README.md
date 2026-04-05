---

# 🏢 Employee Management System

A Spring Boot REST API for managing employees, departments, tasks, performance reviews, and feedback within an organization.

Built using Spring Boot, Spring Data JPA, H2 Database, IntelliJ IDEA, and tested with Postman.

---

## 🚀 Features

* Manage Departments
* Manage Employees
* Assign Tasks to Employees
* Record Performance Reviews
* Store Employee Feedback
* Filter performance reviews by date range

---

## 🛠️ Tech Stack

* Spring Boot
* Spring Data JPA
* H2 In-Memory Database
* Maven
* Postman
* IntelliJ IDEA

---

## ▶️ Running the Project

1. Clone the repository
2. Open in IntelliJ IDEA
3. Run the main Spring Boot application

Server runs at:

```
http://localhost:8080
```

---

## 🗄️ H2 Database

Access H2 Console:

```
http://localhost:8080/h2-console
```

Use the following:

* JDBC URL: `jdbc:h2:mem:performance_db`
* Username: `sa`
* Password: (leave blank)

Note: This project uses an in-memory database. Data resets when the application restarts.

---

## 🧪 API Endpoints

### 🏬 Departments

* `POST /departments`
* `GET /departments`
* `GET /departments/{id}`

### 👤 Employees

* `POST /employees`
* `GET /employees`
* `GET /employees/{id}`
* `GET /employees/department/{id}`

### 📋 Tasks

* `POST /tasks`
* `GET /tasks`
* `GET /tasks/{id}`
* `GET /tasks/employee/{id}`

### ⭐ Performance Reviews

* `POST /reviews`
* `GET /reviews`
* `GET /reviews/employee/{id}`
* `GET /reviews/filter?start=YYYY-MM-DD&end=YYYY-MM-DD`

### 💬 Feedback

* `POST /feedbacks`
* `GET /feedbacks`
* `GET /feedbacks/{id}`
* `GET /feedbacks/employee/{id}`

---

## 🧠 Architecture

Layered Architecture:

Controller → Service → Repository → Database

Entity Relationships:

* Employee → Many-to-One → Department
* Task → Many-to-One → Employee
* PerformanceReview → Many-to-One → Employee
* Feedback → Many-to-One → Employee

---

## 📌 Notes

* Backend REST API project (No frontend included)
* APIs tested using Postman
* Database verified using H2 Console
* Runs locally on port 8080

---

## 🏁 Conclusion

This project demonstrates a structured RESTful backend application using Spring Boot and JPA, implementing CRUD operations, entity relationships, filtering, and clean layered architecture. It serves as a foundational backend system for an Employee Management platform.

---
