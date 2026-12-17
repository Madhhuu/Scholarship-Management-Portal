# Day 27: REST Design Principles

## Objective
Design RESTful APIs for the Scholarship Management Portal using correct HTTP methods, resource naming conventions, status codes, idempotency and statelessness.

## 1. REST Principles

REST stands for Representational State Transfer.

REST APIs allow clients and servers to communicate using HTTP.

Key principles:
- Resources represent entities such as students, schemes and applications.
- Use nouns instead of action names in URLs.
- Use plural resource names.
- Use HTTP methods according to their purpose.
- Keep APIs stateless.
- Use appropriate HTTP status codes.
- Version APIs using `/api/v1`.

## 2. HTTP Methods

| Method | Purpose | Safe | Idempotent |
|---|---|---|---|
| GET | Retrieve data | Yes | Yes |
| POST | Create a resource | No | No |
| PUT | Replace a resource | No | Yes |
| PATCH | Partially update a resource | No | Not necessarily |
| DELETE | Delete a resource | No | Yes |

## 3. HTTP Status Codes

| Status | Meaning | Example |
|---|---|---|
| 200 | OK | Successful GET or update |
| 201 | Created | Student registration |
| 204 | No Content | Successful deletion |
| 400 | Bad Request | Invalid request format |
| 401 | Unauthorized | Authentication required |
| 403 | Forbidden | User lacks permission |
| 404 | Not Found | Student does not exist |
| 409 | Conflict | Duplicate application |
| 422 | Unprocessable Content | Valid JSON with invalid business data |
| 500 | Internal Server Error | Unexpected server error |

## 4. Resource Naming

Good examples:
- `/api/v1/students`
- `/api/v1/schemes`
- `/api/v1/applications`
- `/api/v1/documents`
- `/api/v1/institutes`

Avoid:
- `/getStudents`
- `/deleteScheme`
- `/createApplication`

Use nouns and let HTTP methods describe the action.

## 5. Scholarship Portal REST API Design

| Resource | Method | URL | Purpose | Success Status |
|---|---|---|---|---|
| Students | POST | /api/v1/students | Register student | 201 |
| Students | GET | /api/v1/students/{id} | Get student | 200 |
| Students | PUT | /api/v1/students/{id} | Replace student details | 200 |
| Students | PATCH | /api/v1/students/{id} | Update selected details | 200 |
| Students | DELETE | /api/v1/students/{id} | Delete student | 204 |
| Schemes | POST | /api/v1/schemes | Create scheme | 201 |
| Schemes | GET | /api/v1/schemes | List schemes | 200 |
| Schemes | GET | /api/v1/schemes/{id} | Get scheme details | 200 |
| Schemes | PUT | /api/v1/schemes/{id} | Replace scheme | 200 |
| Schemes | DELETE | /api/v1/schemes/{id} | Delete scheme | 204 |
| Applications | POST | /api/v1/applications | Submit application | 201 |
| Applications | GET | /api/v1/applications/{id} | Get application | 200 |
| Applications | GET | /api/v1/students/{id}/applications | List student's applications | 200 |
| Applications | PATCH | /api/v1/applications/{id}/status | Update application status | 200 |
| Documents | POST | /api/v1/applications/{id}/documents | Upload document | 201 |
| Documents | GET | /api/v1/documents/{id} | Get document details | 200 |
| Verifications | POST | /api/v1/applications/{id}/verifications | Record verification | 201 |
| Disbursements | POST | /api/v1/applications/{id}/disbursements | Record disbursement | 201 |

## 6. Idempotency

An operation is idempotent when repeating the same request produces the same intended server state.

Examples:
- GET: Repeating a request does not change data.
- PUT: Repeating the same update keeps the same resource state.
- DELETE: Deleting an already deleted resource does not restore or further change it.
- POST: Repeating a creation request can create duplicates unless the API uses an idempotency key or duplicate protection.

## 7. Statelessness

Each API request must contain the information required to process it.

The server should not depend on previous requests to understand the current request.

Example:
- Client sends an authentication token with each protected request.
- Server validates the token for each request.
- Server processes the request independently.

## 8. HATEOAS Awareness

HATEOAS means Hypermedia as the Engine of Application State.

An API response can include links to related actions.

Example:

{
  "applicationId": 101,
  "status": "SUBMITTED",
  "_links": {
    "self": "/api/v1/applications/101",
    "documents": "/api/v1/applications/101/documents"
  }
}

## 9. API Design Rules

1. Use plural nouns for collection resources.
2. Use lowercase URLs.
3. Separate words using hyphens if needed.
4. Use `/api/v1` for versioning.
5. Use GET for reading.
6. Use POST for creating.
7. Use PUT for complete replacement.
8. Use PATCH for partial updates.
9. Use DELETE for deletion.
10. Return appropriate HTTP status codes.

## Conclusion

The Scholarship Management Portal API design follows REST principles through resource-based URLs, correct HTTP methods, appropriate status codes, idempotent operations and stateless communication.