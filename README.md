# EMS Login Management System

A standalone REST login/authentication module built with Java 17, Spring Boot 3.4.2, Maven, PostgreSQL, Spring Security, BCrypt and JWT. It intentionally has no employee CRUD and no multi-role RBAC.

## Requirements
- JDK 17+
- Maven 3.8+
- Docker Desktop (recommended) or PostgreSQL 16
- IntelliJ IDEA (recommended)
- Postman

## 1. Start PostgreSQL with Docker
From this project folder:

```bash
docker compose up -d
```

Database: `employee_management_system`  
Username: `ems_user`  
Password: `ems_password`  
Port: `5432`

The application creates/updates the `users` table automatically using Hibernate (`ddl-auto=update`).

## 2. Run the Spring Boot application
Open the folder in IntelliJ as a Maven project, wait for dependencies to download, then run `EmsLoginApplication.java`.

Or run from terminal:

```bash
mvn spring-boot:run
```

Application base URL: `http://localhost:8080`

## 3. Test APIs in Postman

### Register
`POST http://localhost:8080/api/v1/auth/register`

Header: `Content-Type: application/json`

```json
{
  "fullName": "Vivek Patel",
  "email": "vivek@example.com",
  "password": "StrongPass123"
}
```

Expected: HTTP 201, user details and a JWT access token. Password is stored as a BCrypt hash, never as plain text.

### Login
`POST http://localhost:8080/api/v1/auth/login`

```json
{
  "email": "vivek@example.com",
  "password": "StrongPass123"
}
```

Expected: HTTP 200 and a JWT access token.

### Get current logged-in user (protected)
`GET http://localhost:8080/api/v1/auth/me`

Header:

`Authorization: Bearer <paste-access-token-here>`

Expected: HTTP 200 and the authenticated user's id, full name and email. Without a valid token, Spring Security returns HTTP 401.

## API summary
| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/v1/auth/register` | Public |
| POST | `/api/v1/auth/login` | Public |
| GET | `/api/v1/auth/me` | JWT required |

## Logout
This project uses stateless JWT authentication. For this starter project, logout means deleting the access token from the client (for example, Postman/local storage). The server does not maintain a token blacklist, so a copied token remains valid until it expires. Add token revocation/refresh-token storage if server-side logout is required.

## Configuration
Database and JWT settings are in `src/main/resources/application.properties`. Override them with environment variables:
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET` (use a strong random secret of at least 32 bytes)
- `JWT_EXPIRATION_MS`

The values in this starter are for local development only. Before production, use HTTPS, secrets management, stricter CORS rules, database backups, migrations (Flyway/Liquibase), token revocation/refresh-token strategy, and security review. Do not expose PostgreSQL publicly.

## Project structure
```
src/main/java/com/ems/login
├── config/       SecurityFilterChain and password encoder
├── controller/   Authentication REST endpoints
├── dto/          Request and response records
├── entity/       JPA user entity
├── exception/    Consistent API error handling
├── repository/   Spring Data JPA repository
├── security/     UserDetailsService and JWT filter
└── service/      Authentication and JWT logic
```
