# To-do application

A task management application built as a learning project to explore server-side rendering.

🔗 **Live Demo:
** [https://alex-pash.ddns.net/todo/task/board](https://alex-pash.ddns.net/todo/task/board)

## 🚧 Status

Development complete. This project successfully served its purpose as a learning exercise and is now in maintenance-only
mode. No new features are planned.

## 🎯 Purpose

This project was created to gain hands-on experience with enterprise-grade technologies and patterns:

- Server-side rendering with Thymeleaf
- Implementing secure authentication with JWT and Spring Security
- Database design and relationships
- Database versioning and migration strategies
- Deployment and server configuration

## ✨ Features

- **Task Board** – Visual Kanban-style board with different statuses (To Do, In Progress, Done)
- **Task List** – Comprehensive list view with filtering capabilities
- **CRUD operations for tasks** – Create, read, update, and delete tasks
- **Authentication** – Secure login via Keycloak integration
- **Authorization** – Role-based access control for different user permissions

## 🛠️ Tech Stack

### Frontend

- **Thymeleaf** – Server-side Java template engine

### Backend

- **Spring Boot** – Application framework
- **Spring Data JPA** – Data persistence layer
- **Spring Security** – Authentication and authorization
- **KeyCloak** – Identity and access management
- **PostgreSQL** – Primary relational database
- **MapStruct** – Compile-time code generator for bean mappings
- **Lombok** – Boilerplate code reduction
- **Flyway** – Database migration tool

## 🏗️ Architecture

![Architecture Diagram](docs/architecture.png)

## 📸 Screenshots

### Board Page

![Board](docs/screenshots/board.png)

### All Tasks Page

![Tasks](docs/screenshots/tasks.png)

### Create task page

![Create_Task](docs/screenshots/create_task.png)