# Day 29: RESTful API Development Part 2

## Project
Scholarship Management Portal

## Objective
To extend the Scholarship Scheme REST API with content negotiation, partial updates using PATCH, nested resources, and API versioning.

## Technologies
- Java 21
- Spring Boot
- Spring MVC
- Maven
- Jackson XML
- MySQL
- Postman

## Features Implemented

### 1. Content Negotiation
Configured the API to support JSON and XML response formats using the HTTP Accept header.

- application/json
- application/xml

### 2. PATCH Support
PATCH is used to update selected fields of an existing scholarship scheme without replacing the complete resource.

### 3. Nested Resources
Implemented nested eligibility endpoints:

- POST `/api/v1/schemes/{schemeId}/eligibility`
- GET `/api/v1/schemes/{schemeId}/eligibility`

### 4. API Versioning
Used URL-based versioning with the `/api/v1/` prefix.

## Existing API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/v1/schemes | Create scheme |
| GET | /api/v1/schemes | Retrieve schemes |
| GET | /api/v1/schemes/{schemeId} | Retrieve scheme by ID |
| POST | /api/v1/schemes/{schemeId}/eligibility | Add eligibility rule |
| GET | /api/v1/schemes/{schemeId}/eligibility | Retrieve eligibility rules |

## Learning Outcome
Learned content negotiation, JSON and XML representations, PATCH semantics, nested REST resources, request mapping, and API versioning.