# Day 26 Output

## Project
scheme-service

## Completed Work
- Generated Spring Boot project.
- Added Web, Actuator, DevTools and Configuration Processor dependencies.
- Created application.yml.
- Created application-dev.yml.
- Created application-prod.yml.
- Created SchemeProperties.java.
- Enabled configuration properties.
- Created SchemeController.java.

## Expected API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/v1/schemes | Check service |
| GET | /api/v1/schemes/config | View configuration |
| GET | /actuator/health | Health status |

## Expected Profile Results

Development:
- Port: 8081
- Service: scheme-service-dev
- Maximum schemes per page: 5

Production:
- Port: 8082
- Service: scheme-service
- Maximum schemes per page: 20

## Pending Verification
- Maven build success.
- Application startup in dev profile.
- Application startup in prod profile.
- Actuator health endpoint.
- Auto-configuration debug report.

Note: These are expected results. Record actual results after running the application.
