# Day 30 Output

## 1. Bean Validation
Added validation rules to request DTOs using @NotBlank, @Email, @Size, @Positive, and @Valid.

## 2. Global Exception Handling
Used @RestControllerAdvice to handle validation and application exceptions centrally.

## 3. ProblemDetail
Configured structured error responses containing HTTP status, title, detail, and field-level errors.

## 4. Custom Validator
Created a custom scholarship amount validation rule.

## 5. Testing
Expected invalid inputs to return HTTP 400 with meaningful validation messages instead of HTTP 500.

## 6. Conclusion
Implemented validation and centralized error handling to improve API reliability and provide clear feedback for invalid requests.