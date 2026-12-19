# Day 30: Validation and Error Handling

## Project
Scholarship Management Portal

## Objective
To implement request validation, custom business validation, and centralized exception handling in the Scholarship Scheme REST API.

## Implementation
1. Added Bean Validation annotations to request DTOs.
2. Used @Valid to validate incoming requests.
3. Implemented global exception handling using @RestControllerAdvice.
4. Used ProblemDetail to return structured error responses.
5. Added field-level validation error messages.
6. Created a custom validator for scholarship amount validation.

## Expected Error Handling
- Invalid request: 400 Bad Request
- Student or scheme not found: 404 Not Found
- Duplicate record: 409 Conflict
- Unexpected server error: 500 Internal Server Error

## Learning Outcome
Learned Bean Validation, custom validators, centralized exception handling, ProblemDetail, and REST API error response design.