# 🐾 Moayyan

Moayyan is a backend REST API built with **Kotlin** and **Spring Boot** that helps users report injured animals and allows veterinary clinics to manage and respond to those reports.

The system supports authentication, role-based authorization, ticket assignment, media management, and clinic operations through secure REST APIs.

---

## ✨ Features

- 🔐 JWT Authentication & Authorization
- 👤 User Registration & Login
- 🏥 Clinic Management
- 🎫 Create and Manage Animal Rescue Tickets
- 📷 Multiple Images per Ticket
- 📌 Assign Tickets to Clinics
- 🔄 Update Ticket Status
- 🔍 Retrieve Open and Assigned Tickets
- 📄 Interactive Swagger API Documentation

---

## 🏗️ Project Structure

```
src/main/kotlin
│
├── components
│   ├── auth
│   ├── users
│   ├── clinics
│   ├── tickets
│   └── media
│
├── shared
│   ├── config
│   ├── filter
│   ├── service
│   └── exceptions
│
└── resources
    └── db
        └── changesets
```

Each feature follows a layered architecture:

- Controller
- Service
- Repository
- Entity
- Request / Response DTOs

---

## 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| Kotlin | Programming Language |
| Spring Boot | REST API Framework |
| Spring Security | Authentication & Authorization |
| JWT | Secure Authentication |
| Spring Data JPA | Database Access |
| Hibernate | ORM |
| PostgreSQL | Database |
| Liquibase | Database Versioning |
| Swagger / OpenAPI | API Documentation |
| Gradle | Build Tool |
| Java 17 | Runtime |

---

## 🔒 Authentication

The application uses **JWT Bearer Tokens**.

Protected endpoints require:

```
Authorization: Bearer <your_token>
```

User roles:

- USER
- CLINIC_ADMIN
- SUPER_ADMIN

Each role has different permissions enforced by Spring Security.

---

## 🗄 Database

The project uses **PostgreSQL** with **Liquibase** for schema management.

Main tables:

- users
- clinics
- tickets
- media

Relationships:

- One User → Many Tickets
- One Clinic Admin → One Clinic
- One Ticket → Many Media Files

---

## 📷 Ticket Media

Each ticket can contain multiple images.

Media information is stored separately from tickets, allowing unlimited images per ticket.

Example:

```
Ticket
 ├── image_1
 ├── image_2
 └── image_3
```

---

## 📖 API Documentation

After starting the application:

```
http://localhost:9090/swagger-ui.html
```

---

## ▶️ Run the Project

Clone the repository

```bash
git clone <repository-url>
```

Start PostgreSQL.

Configure `application.properties`.

Run:

```bash
./gradlew bootRun
```

The server starts on:

```
http://localhost:9090
```

---

## 📌 Architecture

The project follows a layered architecture:

```
Controller
      ↓
Service
      ↓
Repository
      ↓
Database
```

This keeps business logic separated from API and persistence layers, making the project easier to maintain and extend.
