# Spring Boot CRUD Application with Spring Security

A user management CRUD web application built with Spring Boot, Spring Security, Spring Data JPA, Thymeleaf, Jakarta Bean Validation, and MySQL.

## Tech Stack

- **Java** (project target compatibility: Java 17)
- **Spring Boot** (embedded Tomcat, auto-configuration, Spring Web)
- **Spring Security** (authentication, role-based authorization, BCrypt password encoding, CSRF protection)
- **Spring Data JPA / Hibernate** (`JpaRepository` data access layer, `ddl-auto=update`, SQL logging enabled)
- **Thymeleaf** (server-side HTML templates and forms, hidden HTTP method filter enabled for `PATCH`/`DELETE`)
- **Jakarta Validation** (`@NotBlank`, `@Size`, `@Email`)
- **MySQL** (relational database)
- **Maven** (build and dependency management)

## Security & Roles

- Authentication is performed by **email** and password encrypted with **BCrypt**.
- `ROLE_ADMIN` redirects to `/admin` after login and has access to user management (`/admin/**`) as well as `/user`.
- `ROLE_USER` redirects to `/user` after login and receives `403 Forbidden` when attempting to access `/admin/**`.
- Logout is handled via `POST /logout` (with CSRF token) and redirects to `/login?logout`.

## Features & Endpoints

- `GET /login` — custom login page
- `POST /logout` — log out of the current session
- `GET /user` — authenticated user profile page (`ROLE_USER`, `ROLE_ADMIN`)
- `GET /admin` — view all users (`ROLE_ADMIN`)
- `GET /admin/new` — display the create user form (`ROLE_ADMIN`)
- `POST /admin` — create a new user with field validation (`ROLE_ADMIN`)
- `GET /admin/{id}/edit` — display the edit user form (`ROLE_ADMIN`)
- `PATCH /admin/{id}` — update an existing user (`ROLE_ADMIN`)
- `DELETE /admin/{id}` — delete a user (`ROLE_ADMIN`)

## Setup and Running

1. Install and start MySQL, then create the database configured in `application.properties` (`crud_app_db`):

```sql
CREATE DATABASE IF NOT EXISTS crud_app_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Ensure roles exist in the database (`ROLE_ADMIN` and `ROLE_USER`) so user creation and role checks work properly.

3. Set the `SPRING_DATASOURCE_PASSWORD` environment variable (`spring.datasource.url` is already set to `jdbc:mysql://localhost:3306/crud_app_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true` and `spring.datasource.username` to `root` in `application.properties`):

PowerShell:

```powershell
$env:SPRING_DATASOURCE_PASSWORD="your_mysql_password"
```

Linux / macOS:

```bash
export SPRING_DATASOURCE_PASSWORD="your_mysql_password"
```

4. Run the application from the project root directory:

```bash
mvn spring-boot:run
```

5. Open the application in your browser:

```text
http://localhost:8080/login
```