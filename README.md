# JWT Authentication System

## Overview

This project is a comprehensive implementation of JWT (JSON Web Token) based authentication system built with Spring Boot. It demonstrates modern security practices for securing REST APIs using stateless authentication with role-based access control (RBAC).

### Project Purpose

The project serves as a complete reference implementation for:
- Understanding JWT token-based authentication flow
- Implementing secure user registration and login mechanisms
- Building role-based authorization (USER and ADMIN roles)
- Integrating Spring Security with custom JWT filters
- Managing user data with PostgreSQL database

### Key Concepts Demonstrated

- **JWT Token Generation**: Creating signed tokens with expiration
- **Token Validation**: Verifying token signature and expiration in custom filter
- **Password Security**: BCrypt encryption for secure password storage
- **Stateless Authentication**: No server-side sessions, pure token-based auth
- **Role-Based Access Control**: Different access levels for USER and ADMIN roles
- **Security Configuration**: Spring Security setup with custom filters
- **Database Integration**: JPA/Hibernate with PostgreSQL for user persistence

### Authentication Flow

1. **Registration**: User registers with email/password → Password encrypted with BCrypt → Stored in PostgreSQL
2. **Login**: User credentials validated → JWT token generated → Token returned to client
3. **Protected Access**: Client includes token in Authorization header → Custom filter validates token → Security context set → Request proceeds
4. **Authorization**: User roles checked against endpoint requirements → Access granted or denied

### Architecture Highlights

- **JwtAuthenticationFilter**: Intercepts requests, extracts and validates JWT tokens
- **SecurityConfig**: Configures Spring Security, defines protected endpoints, sets up JWT filter
- **JwtService**: Handles token generation, validation, and claim extraction
- **CustomUserDetailsService**: Loads user details from database for authentication
- **AuthController**: Exposes registration and login endpoints

This project is ideal for developers learning about modern authentication patterns and serves as a foundation for building secure Spring Boot applications.

---

A Spring Boot application implementing JWT (JSON Web Token) based authentication with role-based authorization for USER and ADMIN roles.

## Features

- **User Registration** - New users can register with email and password
- **User Login** - Authentication with JWT token generation
- **JWT Token Validation** - Secure token-based authentication
- **Role-Based Access Control** - USER and ADMIN roles with different access levels
- **Password Encryption** - BCrypt encryption for secure password storage
- **Stateless Authentication** - No server-side session management
- **Database Integration** - PostgreSQL with JPA/Hibernate

## Technology Stack

- Java 17+
- Spring Boot 3.x
- Spring Security 6.x
- JWT (io.jsonwebtoken)
- PostgreSQL
- Maven
- Lombok

## Project Structure

```
src/main/java/com/monika/JWTAuthentication/
├── controller/
│   ├── AuthController.java       # Registration and login endpoints
│   └── TestUserController.java   # Test endpoints for authentication
├── dto/
│   ├── AuthResponse.java        # JWT token response
│   ├── LoginRequest.java         # Login request DTO
│   └── RegisterRequest.java      # Registration request DTO
├── entity/
│   └── User.java                 # User entity with roles
├── enums/
│   └── Role.java                 # USER and ADMIN roles
├── exception/
│   └── EmailAlreadyExistsException.java
├── repository/
│   └── UserRepository.java      # User data access
├── security/
│   ├── JwtAuthenticationFilter.java  # JWT token validation filter
│   └── SecurityConfig.java           # Security configuration
├── service/
│   ├── AuthService.java
│   ├── JwtService.java           # JWT token generation and validation
│   └── impl/
│       ├── AuthServiceImpl.java
│       └── CustomUserDetailsService.java
└── JwtAuthenticationApplication.java
```

## Database Configuration

Configure PostgreSQL in `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: <url>
    username: <your_username>
    password: <your_password>
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

jwt:
  secret: your-secret-key
```

## Setup Instructions

1. **Clone the repository**
2. **Configure PostgreSQL database**
   - Create database: `jwt_db`
   - Update credentials in `application.yaml`
3. **Build the project**
   ```bash
   mvn clean install
   ```
4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```
5. **Application will start on port 8080**

## API Endpoints

### Public Endpoints (No Authentication Required)

#### Register User
- **POST** `/auth/register`
- **Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```
- **Response:** "User Registered Successfully"

#### Login
- **POST** `/auth/login`
- **Request Body:**
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```
- **Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Protected Endpoints (JWT Token Required)

All protected endpoints require the JWT token in the Authorization header:
```
Authorization: Bearer <your_jwt_token>
```

#### Test Hello Endpoint
- **GET** `/test/hello`
- **Access:** USER and ADMIN
- **Response:** "Hello! JWT Authentication Successful"

#### User Endpoint
- **GET** `/test/user`
- **Access:** USER and ADMIN
- **Response:** "User endpoint - accessible by USER and ADMIN"

#### Admin Endpoint
- **GET** `/test/admin`
- **Access:** ADMIN only
- **Response:** "Admin endpoint - accessible only by ADMIN"

## Testing with Postman

### 1. Register a User
- Method: POST
- URL: `http://localhost:8080/auth/register`
- Body (raw JSON):
```json
{
  "name": "Test User",
  "email": "user@test.com",
  "password": "password123"
}
```

### 2. Login to Get Token
- Method: POST
- URL: `http://localhost:8080/auth/login`
- Body (raw JSON):
```json
{
  "email": "user@test.com",
  "password": "password123"
}
```
- Copy the token from response

### 3. Access Protected Endpoint
- Method: GET
- URL: `http://localhost:8080/test/hello`
- Headers:
  - Key: `Authorization`
  - Value: `Bearer <paste_token_here>`

### 4. Test Admin Endpoint (Will fail for USER role)
- Method: GET
- URL: `http://localhost:8080/test/admin`
- Headers:
  - Key: `Authorization`
  - Value: `Bearer <paste_token_here>`
- Expected Response: 403 Forbidden

## Security Features

- **JWT Token Expiration:** 1 hour
- **Password Encryption:** BCrypt hashing
- **CSRF Protection:** Disabled for API
- **Session Management:** Stateless
- **Role-Based Authorization:** USER and ADMIN roles
- **Token Validation:** Signature verification and expiration check

## Default Roles

- **USER** - Default role for new registrations
- **ADMIN** - Administrative access (requires manual database assignment)

## Error Handling

- **401 Unauthorized** - Missing or invalid token
- **403 Forbidden** - Insufficient permissions
- **400 Bad Request** - Invalid input data
- **409 Conflict** - Email already exists

## Future Enhancements

- Token refresh mechanism
- Email verification
- Password reset functionality
- Rate limiting
- OAuth2 integration
- API documentation with Swagger/OpenAPI


