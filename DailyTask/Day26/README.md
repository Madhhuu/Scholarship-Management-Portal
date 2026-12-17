# Day 26: Spring Boot Fundamentals

## Objective
Build a Spring Boot Scheme Service with profile-based configuration and externalised application settings.

## Technologies
- Java 21
- Spring Boot
- Maven
- Spring Web
- Spring Boot Actuator
- Spring Boot DevTools
- YAML configuration

## Implemented Features
1. Spring Boot project generated using Spring Initializr.
2. Layered package structure.
3. External configuration using `@ConfigurationProperties`.
4. Development and production profiles.
5. REST endpoints for the Scheme Service.
6. Actuator health monitoring.
7. Spring Boot auto-configuration report.

## Configuration Properties

| Property | Development | Production |
|---|---|---|
| Service name | scheme-service-dev | scheme-service |
| Max schemes per page | 5 | 20 |
| Support email | dev@scholarship.com | support@scholarship.com |

## Profiles

- `application.yml`: Common application configuration.
- `application-dev.yml`: Development settings.
- `application-prod.yml`: Production settings.

## Package Structure

- config: Configuration properties.
- controller: REST API endpoints.
- service: Business logic.
- repository: Data access.
- entity: Domain entities.
- dto: Request and response objects.

## Testing

Development:
`.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"`

Production:
`.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=prod"`

Auto-configuration report:
`.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--debug"`

## Expected Result
The application should start successfully under both profiles and expose the Actuator health endpoint.

## Learning Outcome
Understood Spring Boot starters, auto-configuration, layered architecture, externalised configuration, profiles and Actuator.
