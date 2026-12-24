# Day 41: Mockito Service Tests

This is a small, self-contained Maven practice project for the Mockito task, adapted to a Scholarship Management Portal scenario.

## What it demonstrates

- `@Mock`: creates fake repository and notification dependencies.
- `@InjectMocks`: creates the service and injects its mocked dependencies.
- `when(...).thenReturn(...)`: stubs a successful response.
- `when(...).thenThrow(...)`: stubs a failure.
- `verify(...)`, `times(...)`, `never()`: verifies interactions.
- `ArgumentCaptor`: captures the entity passed to `save(...)`.
- BDDMockito: uses `given(...)` and `then(...)`.
- Unit tests run without connecting to MySQL or another real database.

## Project structure

```text
src/
  main/java/com/scholarship/day41/
    Application.java
    ApplicationRepository.java
    NotificationSender.java
    ScholarshipApplicationService.java
    DuplicateApplicationException.java
  test/java/com/scholarship/day41/
    ScholarshipApplicationServiceTest.java
```

## Run

Requires JDK 21 and Maven:

```bash
mvn test
```

## How to adapt this to your main Scholarship Management Portal

This package is a working learning example, not a verified drop-in patch for your GitHub repository. I could not inspect the repository files through the provided link.

To move the tests into your project:

1. Open your actual `ApplicationService` or equivalent service.
2. Identify the repository and notification/email dependencies injected into it.
3. Replace the example `ScholarshipApplicationService`, `ApplicationRepository`, and `NotificationSender` names with your actual class and method names.
4. Keep the tests under `src/test/java` in the matching package.
5. Keep unit tests isolated. Do not use `@SpringBootTest` or a real MySQL connection for these Mockito service tests.

If your project already has an `Application` entity or service with different fields, retain your existing model. Do not copy the example entity over your project entity.

## Test cases included

| Test | Expected behaviour |
|---|---|
| submitApplication_success | Saves the application and sends notification |
| submitApplication_duplicate | Throws duplicate exception and does not notify |
| submitApplication_repositoryFailure | Propagates repository failure and does not notify |
| submitApplication_bdd_success | Same success flow written in BDDMockito style |

## Important: "Do not mock what you own too much"

Mock external collaborators at the service boundary, such as repositories, email gateways, or payment clients. Do not mock every small helper or value object inside your own business logic. Test your actual business rules with real objects wherever practical.
