# Day 42 quick notes

## Test slices vs full context

| Annotation | What it loads | Use |
|---|---|---|
| `@WebMvcTest` | MVC/controller layer | Controller and HTTP tests |
| `@DataJpaTest` | JPA repositories and entity mappings | Repository/database mapping tests |
| `@SpringBootTest` | Full Spring application context | Integration across multiple layers |

## MockMvc

MockMvc sends simulated HTTP requests to your Spring MVC controller. It checks status codes, headers, and JSON response fields.

Example JSON assertion:

```java
.andExpect(jsonPath("$.status").value("SUBMITTED"));
```

## Security tests

`@WithMockUser` supplies a test user without logging in through the real login API.

```java
@Test
@WithMockUser(username = "hema", roles = "STUDENT")
void studentCanCreateApplication() {
    // perform MockMvc request
}
```

The sample uses `.with(user(...))` to keep each request's role visible beside the request.

- 401: not authenticated.
- 403: authenticated, but role/permission is insufficient.

## Testcontainers MySQL

`@Testcontainers` enables Testcontainers support.
`@Container` marks the MySQL container managed for the test.
`@DynamicPropertySource` passes the temporary container's connection settings to Spring.

Docker must be running.

## Clean-machine checklist

- Install JDK 21.
- Install Maven.
- Install and start Docker.
- Run `mvn test`.
- Do not depend on your local development database.
