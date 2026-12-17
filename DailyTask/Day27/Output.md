# Day 27 Output: REST Design Principles

## Project
Scholarship Management Portal

## Objective
Design RESTful API endpoints for student, scheme, application, document, verification and disbursement resources.

## Deliverables

- REST API design table.
- HTTP methods and their purposes.
- HTTP status code mapping.
- Resource naming conventions.
- Idempotency explanation.
- Statelessness explanation.
- HATEOAS example.

## Sample API Requests and Responses

### 1. Register Student

Method: POST

URL: `/api/v1/students`

Request:
```json
{
  "fullName": "Arun Kumar",
  "email": "arun@example.com",
  "course": "ECE"
}
```

Expected response status: 201 Created.

### 2. Get Student

Method: GET

URL: `/api/v1/students/101`

Expected response status: 200 OK.

### 3. Submit Application

Method: POST

URL: `/api/v1/applications`

Expected response status: 201 Created.

### 4. Update Application Status

Method: PATCH

URL: `/api/v1/applications/101/status`

Request:
```json
{
  "status": "APPROVED"
}
```

Expected response status: 200 OK.

### 5. Delete Student

Method: DELETE

URL: `/api/v1/students/101`

Expected response status: 204 No Content.

## REST API Design Review

| Bad Endpoint | Correct Endpoint | Reason |
|---|---|---|
| GET /deleteBook?id=5 | DELETE /api/v1/books/5 | Use DELETE |
| GET /getStudents | GET /api/v1/students | Use resource name |
| POST /createScheme | POST /api/v1/schemes | POST already means create |
| GET /updateStudent/5 | PUT /api/v1/students/5 | Use PUT for replacement |
| POST /removeApplication/5 | DELETE /api/v1/applications/5 | Use DELETE |
| GET /student | GET /api/v1/students | Use plural collection |
| POST /getScheme/10 | GET /api/v1/schemes/10 | Use GET to retrieve |
| GET /approveApplication/5 | PATCH /api/v1/applications/5/status | Use PATCH for status update |
| POST /uploadDocument | POST /api/v1/applications/5/documents | Nest document under application |
| GET /allApplications | GET /api/v1/applications | Use collection resource |

## Learning Outcomes

- Understood REST architecture.
- Learned HTTP methods and status codes.
- Designed resource-based URLs.
- Understood safe and idempotent methods.
- Learned stateless API communication.
- Understood basic HATEOAS response links.

## Verification

The API design is documented. Implementation and endpoint testing are separate tasks.