# 🐾 Moayyan

Moayyan is a backend REST API built with **Kotlin** and **Spring Boot** to help users report injured animals and connect them with veterinary clinics. The system provides secure authentication, ticket management, clinic management, and media handling through RESTful APIs.

---

## ✨ Features

- 🔐 JWT Authentication & Authorization
- 👤 User Registration & Login
- 🏥 Clinic Management
- 🎫 Create and Manage Tickets
- 📷 Multiple Images per Ticket
- 📌 Assign Tickets to Clinics
- 🔄 Update Ticket Status
- 📄 Swagger API Documentation

---

## 🏗️ Project Structure

The project follows a **Layered Architecture**:

```
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Main modules:

```
components
├── auth
├── users
├── clinics
├── tickets
└── media

shared
├── config
├── filter
├── service
└── exceptions
```

---

## 🛠️ Technologies & Tools

### Backend
- Kotlin
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)

### Database
- PostgreSQL
- Liquibase

### Authentication
- JWT (JSON Web Token)

### Development Tools
- Docker
- Gradle
- Swagger (OpenAPI)
- Postman
- IntelliJ IDEA

### Code Formatting
- Spotless

---

## 🚀 Running the Project

1. Start the PostgreSQL database using Docker.
2. Configure the database connection in `application.properties`.
3. Run the project:

```bash
./gradlew bootRun
```

The application will be available at:

```
http://localhost:9090
```

Swagger UI:

```
http://localhost:9090/swagger-ui.html
```

---

## 🗄️ Database

The project uses **PostgreSQL** with **Liquibase** for database versioning.

Main tables:

- Users
- Clinics
- Tickets
- Media

A ticket can contain multiple images, which are stored separately in the **Media** table.
