# Day 42: Integration Testing

This practice project demonstrates Spring Boot integration testing in a Scholarship Management Portal-style API.

## Topics covered

- `@WebMvcTest` for controller/API slice testing.
- `@DataJpaTest` explained in the notes. The included database test uses a full `@SpringBootTest`.
- `@SpringBootTest` to load the application context.
- MockMvc requests and JSONPath assertions.
- Security testing with `@WithMockUser`.
- HTTP status coverage: 200, 201, 400, 401, 403, and 404.
- Testcontainers MySQL for a real temporary MySQL instance in Docker.

## Requirements

- JDK 21
- Maven 3.9+
- Docker Desktop or Docker Engine running

## Run tests

```bash
mvn test
```

The Testcontainers test needs Docker. It downloads/starts a MySQL container on the first run. If Docker is unavailable, that test will fail to start.

## Test coverage

`ApplicationControllerTest`:
- GET applications: 200
- POST application: 201
- Invalid POST body: 400
- Unauthenticated request: 401
- Authenticated user without required role: 403
- Missing application: 404

`ApplicationMySqlIntegrationTest`:
- Starts MySQL with Testcontainers.
- Loads the full Spring Boot context.
- Saves and reads an application through Spring Data JPA.

## Important adaptation note

The GitHub DailyTask folder URL could not be opened for source inspection in this session. This is therefore a self-contained reference implementation, not a verified edit of your repository.

To add this to your existing Scholarship Management Portal:
1. Compare the example `Application` entity, DTO, repository, service, controller, and security rules with your actual classes.
2. Reuse your existing classes. Do not create duplicate entities or controllers with the same purpose.
3. Move/adapt the test classes under your existing `src/test/java` package.
4. Add only missing test dependencies to your existing `pom.xml`.
5. Replace the example endpoints and role rules with the routes and roles used by your application.

## Test slice comparison

- `@WebMvcTest`: loads MVC/controller-related parts. Mock the service. Best for controller/API behaviour.
- `@DataJpaTest`: loads JPA repositories and entity mappings. Usually uses an embedded test database unless configured otherwise.
- `@SpringBootTest`: loads the full application context. Use for end-to-end integration across Spring components.

## Security status meanings

- 200: request succeeded.
- 201: resource created.
- 400: request data is invalid.
- 401: user is not authenticated.
- 403: user is authenticated but lacks permission.
- 404: requested resource does not exist.
