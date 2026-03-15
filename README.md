# DropZone

A sneaker and streetwear drop tracker built as a Spring Boot 4 project with an MVC interface and a REST API.

## Technologies

| Component | Version |
|---|---|
| Java | 25 |
| Spring Boot | 4.0.3 |
| Spring MVC / Spring Security | 7.x |
| Thymeleaf | 3.x |
| Spring Data JPA / Hibernate | 7.x |
| H2 (in-memory) | runtime |
| Auth0 Java JWT | 4.4.0 |
| springdoc-openapi | 3.0.0 |

## Running the Project in IntelliJ IDEA

1. **Open the project:** `File → Open` → select the `dropzone` folder
2. **SDK:** `File → Project Structure → SDK` → set to **Java 25**
3. **Maven:** IntelliJ will automatically download dependencies; if not, run **Reload Maven Project**
4. **Run:** `DropzoneApplication.java` → right-click → *Run*
5. **Access:** [http://localhost:8080](http://localhost:8080)

## Default User Accounts (in-memory H2)

| Username | Password | Role |
|---|---|---|
| `admin` | `admin123` | ADMIN — full management |
| `user` | `user123` | USER — read and search only |

## MVC Interface

| URL | Description | Access |
|---|---|---|
| `/` | Redirect to `/drops` | — |
| `/auth/login` | Login form | Public |
| `/auth/register` | Registration form | Public |
| `/drops` | Browse and search drops | USER + ADMIN |
| `/drops/{id}` | Drop details | USER + ADMIN |
| `/drops/new` | New drop form | ADMIN |
| `/drops/edit/{id}` | Edit drop form | ADMIN |
| `/drops/delete/{id}` | Delete drop (POST) | ADMIN |

## REST API

Base URL: `/api`

### Authentication

| Method | URL | Description |
|---|---|---|
| `POST` | `/api/auth/login` | Login — returns access + refresh token |
| `POST` | `/api/auth/register` | Register a new user account |
| `POST` | `/api/auth/refresh` | Obtain a new access token |
| `POST` | `/api/auth/logout` | Revoke the refresh token |

### Drops (requires Bearer token)

| Method | URL | Description | Role |
|---|---|---|---|
| `GET` | `/api/drops` | All drops | USER + ADMIN |
| `GET` | `/api/drops/{id}` | Single drop | USER + ADMIN |
| `GET` | `/api/drops/search` | Search (`query`, `category`, `status`, `brand`) | USER + ADMIN |
| `POST` | `/api/drops` | Create new drop | ADMIN |
| `PUT` | `/api/drops/{id}` | Update drop | ADMIN |
| `DELETE` | `/api/drops/{id}` | Delete drop | ADMIN |

### Example: Login and API Usage

```bash
# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Fetch drops using the access token
curl http://localhost:8080/api/drops \
  -H "Authorization: Bearer <access_token>"
```

## Swagger UI

Available at: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

1. Call `POST /api/auth/login` with `admin` / `admin123`
2. Copy the `accessToken` from the response
3. Click **Authorize** (top right) → paste the token
4. Use any of the secured endpoints

## H2 Console

URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:dropzonedb` |
| Username | `sa` |
| Password | *(leave blank)* |

## Project Structure

```
src/main/java/hr/algebra/dropzone/
├── DropzoneApplication.java
├── config/
│   ├── DataInitializer.java      # Sample data on startup
│   ├── OpenApiConfig.java        # Swagger / OpenAPI configuration
│   └── SecurityConfig.java       # Two filter chains (API + MVC)
├── controller/
│   ├── mvc/
│   │   ├── AuthMvcController.java
│   │   ├── DropMvcController.java
│   │   └── HomeController.java
│   └── rest/
│       ├── AuthRestController.java
│       └── DropRestController.java
├── dto/
│   ├── DropDto.java               # Java record
│   └── Dto.java                   # Login/Register/Token records
├── entity/
│   ├── Drop.java
│   ├── RefreshToken.java
│   └── User.java                  # Implements UserDetails
├── enums/
│   ├── DropCategory.java
│   ├── DropStatus.java
│   └── Role.java
├── repository/
│   ├── DropRepository.java
│   ├── RefreshTokenRepository.java
│   └── UserRepository.java
├── security/
│   ├── JwtAuthFilter.java
│   ├── JwtService.java
│   └── UserDetailsServiceImpl.java
└── service/
    ├── AuthService.java
    ├── DropService.java
    └── RefreshTokenService.java
```
