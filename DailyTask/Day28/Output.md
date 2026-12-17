# Day 28 Output: RESTful API Development

## 1. Application Startup

- Application: Scholarship Scheme Service
- Framework: Spring Boot
- Port: 8081
- Profile: dev
- Startup result: Successful

## 2. GET API Verification

Endpoint:

`GET http://localhost:8081/api/v1/schemes`

Observed response:

```json
[]
```

Result: Successful. The endpoint returned an empty JSON array because no schemes had been created.

## 3. CRUD API Design

| Test Case | Method | Expected Status |
|---|---|---|
| Create Scheme | POST | 201 |
| Get All Schemes | GET | 200 |
| Search Scheme | GET | 200 |
| Get Scheme by ID | GET | 200 |
| Update Scheme | PUT | 200 |
| Delete Scheme | DELETE | 204 |

## 4. Sample POST Request

```json
{
  "name": "Merit Scholarship",
  "description": "For academically talented students",
  "annualAmount": 25000,
  "eligibilityCriteria": "Minimum 80% marks",
  "active": true
}
```

Expected response: 201 Created.

## 5. Concepts Practiced

- REST API development
- HTTP methods
- Request and response DTOs
- Path variables
- Query parameters
- ResponseEntity
- Constructor dependency injection
- Layered package architecture
- In-memory data storage

## 6. Verification Status

- [x] Spring Boot application started successfully.
- [x] GET all schemes endpoint tested in browser.
- [ ] POST endpoint tested in Postman.
- [ ] Search endpoint tested.
- [ ] GET by ID endpoint tested.
- [ ] PUT endpoint tested.
- [ ] DELETE endpoint tested.
- [ ] Postman collection exported.

Note: The CRUD endpoint responses listed above are expected results. Only the GET all schemes endpoint has been verified so far.

## 7. Conclusion

The Scholarship Scheme Service was created using Spring Boot with a layered architecture. The GET endpoint was successfully tested. The remaining CRUD endpoints are ready for Postman testing.