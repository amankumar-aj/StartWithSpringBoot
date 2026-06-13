# My First Spring Boot Project

A practice Spring Boot project focused on CRUD operations, REST API design, validation, MongoDB persistence, layered architecture, password hashing, and basic error handling.

The project contains multiple learning examples:

- Simple health check endpoint
- In-memory user CRUD
- Basic in-memory authentication
- BCrypt password hashing examples
- MongoDB user signup/login
- Final MongoDB CRUD practice API
- Layered CRUD structure using Controller, DTO, Service, Repository, and Entity
- Global exception handling and custom error response format

## Tech Stack

- Java 17
- Spring Boot 3.5.13
- Maven
- Spring Web
- Spring Data MongoDB
- Spring Validation
- Thymeleaf
- Spring Security Crypto for BCrypt password hashing
- MongoDB
- JUnit/Spring Boot Test

## Project Structure

```text
src/main/java/com/jhaman/myFirstProject
|-- MyFirstProjectApplication.java
|-- healthController.java
|-- CustomErrorController.java
|-- ErrorResponse.java
|-- GlobalExceptionHandler.java
|-- config
|   `-- SecurityConfig.java
|-- userCrudpractice
|   |-- User.java
|   `-- UsersController.java
|-- UserAuth
|   |-- User.java
|   |-- UserBasicAuthenticationController.java
|   `-- UserHashedAuthenticationController.java
|-- UserCrudwithDB_simple
|   |-- User.java
|   |-- UserRepository.java
|   `-- UserControllerwithDb.java
|-- finalUserCrudPractice
|   |-- Users.java
|   |-- FinalUserRepository.java
|   `-- FinalUsersController.java
`-- CrudLayeredStrcture
    |-- controller/UserController.java
    |-- dto/UserRequestDTO.java
    |-- dto/UserResponseDTO.java
    |-- entity/User.java
    |-- repository/UsersRepository.java
    |-- service/UserService.java
    `-- service/impl/UserServiceImpl.java
```

## Configuration

Application configuration is in `src/main/resources/application.properties`.

```properties
spring.application.name=myFirstProject
server.error.include-message=always
server.error.include-binding-errors=always
spring.data.mongodb.uri=mongodb://localhost:27017/crudUserDb
```

MongoDB must be running locally on port `27017`. The app uses the `crudUserDb` database.

## How to Run

From the project root:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts on:

```text
http://localhost:8080
```

## How to Test

```bash
./mvnw test
```

On Windows PowerShell:

```powershell
.\mvnw.cmd test
```

## Health Check

### GET `/health`

Checks if the application is running.

Response:

```text
OK, Running
```

## Main Recommended API: Layered CRUD

Package:

```text
com.jhaman.myFirstProject.CrudLayeredStrcture
```

Base URL:

```text
/api/users
```

This is the cleanest CRUD implementation in the project because it separates controller, service, repository, DTO, and entity logic.

MongoDB collection:

```text
userProfiles
```

### User Request Body

```json
{
  "fullName": "Aman Kumar Jha",
  "userName": "aman123",
  "email": "aman@example.com",
  "age": 21,
  "password": "test123"
}
```

Validation rules:

- `fullName` is required
- `userName` is required and should be at least 3 characters in the entity
- `email` must be a valid email
- `age` must be at least 18 in the entity
- `password` is required and should be at least 5 characters in the entity

Passwords are stored as BCrypt hashes. Passwords are not returned in `UserResponseDTO`.

### Create User

```http
POST /api/users/create
Content-Type: application/json
```

```json
{
  "fullName": "Aman Kumar Jha",
  "userName": "aman123",
  "email": "aman@example.com",
  "age": 21,
  "password": "test123"
}
```

Success response: `201 Created`

```json
{
  "id": "generated-mongodb-id",
  "fullName": "Aman Kumar Jha",
  "userName": "aman123",
  "email": "aman@example.com",
  "age": 21
}
```

### Get All Users

```http
GET /api/users/all
```

Returns a list of users without passwords.

### Search User

Search by username:

```http
GET /api/users/search?username=aman123
```

Search by email:

```http
GET /api/users/search?email=aman@example.com
```

If neither `email` nor `username` is provided, the service throws an error with message:

```text
Provide email or username
```

### Update User

```http
PUT /api/users/{id}
Content-Type: application/json
```

Example:

```json
{
  "fullName": "Aman Jha",
  "userName": "amanjha",
  "email": "amanjha@example.com",
  "age": 22,
  "password": "newpass123"
}
```

Only non-null fields are updated. If `password` is provided, it is hashed again before saving.

### Delete User

```http
DELETE /api/users/{id}
```

Success response:

```text
204 No Content
```

### Login

```http
POST /api/users/login?email=aman@example.com&password=test123
```

Or:

```http
POST /api/users/login?userName=aman123&password=test123
```

Success response:

```text
Login successful
```

## Final MongoDB CRUD Practice API

Package:

```text
com.jhaman.myFirstProject.finalUserCrudPractice
```

Base URL:

```text
/api/v2.0/users
```

MongoDB collection:

```text
finalUserDb
```

This package contains another complete MongoDB CRUD and authentication practice controller.

### Get All Users

```http
GET /api/v2.0/users
```

Response format:

```json
{
  "message": "Users fetched Successfully",
  "data": []
}
```

### Search User

By username:

```http
GET /api/v2.0/users/search?username=aman123
```

By email:

```http
GET /api/v2.0/users/search?email=aman@example.com
```

### Create User

```http
POST /api/v2.0/users
Content-Type: application/json
```

```json
{
  "fullName": "Aman Kumar Jha",
  "userName": "aman123",
  "email": "aman@example.com",
  "password": "test123",
  "age": 21
}
```

### Update User

```http
PUT /api/v2.0/users/update
Content-Type: application/json
```

This endpoint finds the user by email and verifies the current password before updating.

```json
{
  "email": "aman@example.com",
  "password": "test123",
  "fullName": "Aman Jha",
  "userName": "amanjha",
  "age": 22
}
```

### Delete User

```http
DELETE /api/v2.0/users/{id}
```

Success response:

```text
204 No Content
```

### Signup

```http
POST /api/v2.0/users/signup
Content-Type: application/json
```

```json
{
  "fullName": "Aman Kumar Jha",
  "userName": "aman123",
  "email": "aman@example.com",
  "password": "test123",
  "age": 21
}
```

### Login

```http
POST /api/v2.0/users/login
Content-Type: application/json
```

Using username:

```json
{
  "userName": "aman123",
  "password": "test123"
}
```

Using email:

```json
{
  "email": "aman@example.com",
  "password": "test123"
}
```

## Simple MongoDB Signup/Login API

Package:

```text
com.jhaman.myFirstProject.UserCrudwithDB_simple
```

Base URL:

```text
/api/v1.0/users
```

MongoDB collection:

```text
users
```

### Signup

```http
POST /api/v1.0/users/signup
Content-Type: application/json
```

```json
{
  "fullname": "Aman Kumar Jha",
  "username": "aman123",
  "email": "aman@example.com",
  "password": "test123",
  "age": 21
}
```

The password is hashed using BCrypt before saving.

### Login

```http
POST /api/v1.0/users/login
Content-Type: application/json
```

```json
{
  "username": "aman123",
  "password": "test123"
}
```

Or:

```json
{
  "email": "aman@example.com",
  "password": "test123"
}
```

## In-Memory User CRUD API

Package:

```text
com.jhaman.myFirstProject.userCrudpractice
```

Base URL:

```text
/users
```

This controller stores users in an in-memory `ArrayList`. Data resets whenever the application restarts.

### Get All Users

```http
GET /users
```

### Get User by ID

```http
GET /users/{id}
```

### Create User

```http
POST /users
Content-Type: application/json
```

```json
{
  "name": "Aman",
  "email": "aman@example.com"
}
```

### Update User

```http
PUT /users/{id}
Content-Type: application/json
```

```json
{
  "name": "Aman Jha",
  "email": "amanjha@example.com"
}
```

### Delete User

```http
DELETE /users/{id}
```

## In-Memory Authentication Practice

Package:

```text
com.jhaman.myFirstProject.UserAuth
```

Base URL:

```text
/auth
```

### Basic Signup

```http
POST /auth/basicsignup
```

Stores the password as plain text in memory. This is only for learning.

### Basic Login

```http
POST /auth/basiclogin
```

Checks plain text password from the in-memory list.

### Hashed Signup

```http
POST /auth/signupuser
```

Stores the password as a BCrypt hash in memory.

### Hashed Login

```http
POST /auth/loginuser
```

Verifies the password using BCrypt matching.

## Error Handling

The project has a global exception handler:

```text
GlobalExceptionHandler.java
```

It handles:

- Validation errors with `400 Bad Request`
- Runtime exceptions with `404 Not Found`
- General exceptions with `500 Internal Server Error`
- Missing endpoints with a custom `404 Not Found` response

The custom error response uses:

```text
ErrorResponse.java
```

## Password Hashing

Password hashing is configured in:

```text
config/SecurityConfig.java
```

It exposes a `PasswordEncoder` bean:

```java
@Bean
public PasswordEncoder passEncoder() {
    return new BCryptPasswordEncoder();
}
```

The project uses `spring-security-crypto` only. Full Spring Security authentication is not enabled because `spring-boot-starter-security` is commented out in `pom.xml`.

## Useful cURL Examples

Create a layered CRUD user:

```bash
curl -X POST http://localhost:8080/api/users/create \
  -H "Content-Type: application/json" \
  -d '{"fullName":"Aman Kumar Jha","userName":"aman123","email":"aman@example.com","age":21,"password":"test123"}'
```

Get all layered CRUD users:

```bash
curl http://localhost:8080/api/users/all
```

Login with layered CRUD API:

```bash
curl -X POST "http://localhost:8080/api/users/login?email=aman@example.com&password=test123"
```

Search final CRUD user:

```bash
curl "http://localhost:8080/api/v2.0/users/search?username=aman123"
```

## Notes

- MongoDB must be running before using database-backed endpoints.
- In-memory endpoints lose data after restart.
- Database-backed endpoints save data in MongoDB.
- Passwords are hashed in MongoDB examples.
- The layered CRUD package is the best example to continue improving.
- Some package/class names contain practice spellings such as `CrudLayeredStrcture`; changing them would require updating package declarations and imports.


## Author Details :

| Developer | Profiles |
|----------|----------|
| **Aman Kumar Jha** | [![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/amankumar-aj) [![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/amankumar6174/) |