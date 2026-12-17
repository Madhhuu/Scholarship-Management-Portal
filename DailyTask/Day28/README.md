# Day 28: RESTful API Development

## Project
Scholarship Scheme Service

## Objective
To develop RESTful APIs using Spring Boot and implement CRUD operations with proper HTTP methods and status codes.

## Technologies Used
- Java 21
- Spring Boot
- Maven
- REST API
- Postman
- In-memory storage using ConcurrentHashMap

## Project Structure

```text
scheme/
├── config/
│   └── SchemeProperties.java
├── controller/
│   └── SchemeController.java
├── dto/
│   ├── SchemeRequest.java
│   └── SchemeResponse.java
├── entity/
│   └── Scheme.java
├── service/
│   └── SchemeService.java
└── SchemeServiceApplication.java
```

## API Base URL

`http://localhost:8081/api/v1/schemes`

## API Endpoints

| Operation | HTTP Method | Endpoint | Expected Status |
|---|---|---|---|
| Create Scheme | POST | /api/v1/schemes | 201 Created |
| Get All Schemes | GET | /api/v1/schemes | 200 OK |
| Search Schemes | GET | /api/v1/schemes?keyword=Merit | 200 OK |
| Get Scheme by ID | GET | /api/v1/schemes/{id} | 200 OK |
| Update Scheme | PUT | /api/v1/schemes/{id} | 200 OK |
| Delete Scheme | DELETE | /api/v1/schemes/{id} | 204 No Content |

## Concepts Implemented

1. @RestController for REST API controllers.
2. @RequestMapping for base URL mapping.
3. @GetMapping for retrieving schemes.
4. @PostMapping for creating schemes.
5. @PutMapping for updating schemes.
6. @DeleteMapping for deleting schemes.
7. @PathVariable for retrieving scheme IDs.
8. @RequestParam for searching schemes.
9. @RequestBody for receiving JSON requests.
10. ResponseEntity for controlling HTTP responses.
11. DTO records for request and response data.
12. Constructor dependency injection.

## Storage

The application uses ConcurrentHashMap for temporary in-memory storage. Data is lost when the application restarts.

## Execution

```bash
./mvnw spring-boot:run
```

For Windows:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

## Learning Outcome

Implemented a layered Spring Boot application with RESTful CRUD endpoints, request and response DTOs, query parameters, path variables and appropriate HTTP status codes.