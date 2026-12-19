# Day 29 Output

## 1. Content Negotiation

The API is configured to support JSON and XML response formats.

JSON request header:
`Accept: application/json`

XML request header:
`Accept: application/xml`

## 2. PATCH Concept

PATCH updates only selected fields of a resource while preserving the remaining fields.

Example request:

`PATCH /api/v1/schemes/1`

```json
{
  "annualAmount": 30000
}
```

Expected behavior: Only the annual amount changes.

## 3. Nested Resource

The following nested eligibility endpoints are present:

- `POST /api/v1/schemes/{schemeId}/eligibility`
- `GET /api/v1/schemes/{schemeId}/eligibility`

## 4. Application Build

Maven build completed successfully.

Application startup was successful on port 8082.

## 5. Testing Status

- Maven build: Successful.
- Application startup: Successful.
- JSON response: Not verified through Postman.
- XML response: Not verified through Postman.
- PATCH: Pending implementation and testing.

## 6. Conclusion

The project was extended to support content negotiation and nested eligibility resources. PATCH implementation and endpoint testing remain pending.