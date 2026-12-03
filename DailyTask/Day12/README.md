# Day 12: Assessment 1 - Core Java Checkpoint

## Objective

Integrate the concepts learned from Days 1 to 11 into one plain Java console application.

## Assessment

### Warm-up Quiz

Duration: 30 minutes

Topics:

- Java platform basics
- Language fundamentals
- Control flow
- OOP
- Exception handling
- Collections
- Generics
- Memory management
- AI-assisted Java development

### Practical Assessment

Duration: 3 hours

Build a console application based on the allocated project.

The application must implement two core business flows.

## Core Java Requirements

The application should demonstrate:

- Classes and objects
- Encapsulation
- Constructors
- Inheritance or interfaces
- Method overriding
- Collections
- Generics
- Exception handling
- Custom exceptions
- `equals()` and `hashCode()`
- Appropriate collection selection
- Input validation
- Clean program flow

## Suggested Two Core Flows

For the Scholarship Management Portal:

### Flow 1: Student Application

1. Display available scholarship schemes.
2. Select a scheme.
3. Enter student details.
4. Validate eligibility.
5. Create the application.
6. Store the application.
7. Display application status.

### Flow 2: Application Verification

1. Search for an application.
2. Display application details.
3. Verify required information.
4. Accept or reject the application.
5. Update the application status.
6. Display the final status.

## Exception Handling

Create business exceptions for invalid operations.

Examples:

```text
InvalidApplicationException
DocumentVerificationException
```

The menu should continue running after an error.

Avoid empty catch blocks.

## Collection Usage

Use collections according to their purpose.

Examples:

```text
Map<Integer, Application>
List<Scheme>
Set<String>
Queue<Integer>
```

## Generic Repository

Use the repository pattern from Day 9.

```text
CrudRepository<T, ID>
        |
        v
InMemoryRepository<T, ID>
```

Use the repository for application or student entities.

## OOP Design

Keep business logic separate from the main menu.

Suggested structure:

```text
CoreJavaAssessment
        |
        +-- Student
        +-- Scheme
        +-- Application
        +-- ApplicationService
        +-- InMemoryRepository
        +-- Custom Exceptions
```

## Assessment Checklist

Before submission, verify:

- [ ] Application compiles successfully.
- [ ] Two core flows work.
- [ ] Input validation works.
- [ ] Exceptions are handled.
- [ ] Custom exceptions are used.
- [ ] Collections are used correctly.
- [ ] Generic repository is used.
- [ ] `equals()` and `hashCode()` are implemented where required.
- [ ] No empty catch blocks.
- [ ] Code is readable.
- [ ] Menu recovers after errors.
- [ ] Output is clear.

## Git Submission

After testing:

```text
git status
git add .
git commit -m "Complete Core Java Assessment 1"
git tag v1.0-core-java
git push origin main
git push origin v1.0-core-java
```

## Deliverables

- Working console application
- Git repository
- `README.md`
- `Output.md`
- Git tag: `v1.0-core-java`

## Demo

During the demo, show:

1. Application startup.
2. Core Flow 1.
3. Core Flow 2.
4. Invalid input handling.
5. Exception recovery.
6. Collection/repository usage.
7. Git tag `v1.0-core-java`.