# Day 11: AI Integration - Core Java

## Objective

Learn how to use Copilot for Java boilerplate while critically reviewing AI-generated code.

The goal is not to accept AI code blindly. Generate, inspect, test, identify problems, and fix them.

## Topics Covered

- Copilot for Java boilerplate
- POJO generation
- Collection code generation
- Specific vs vague prompts
- OOP code review
- Encapsulation
- Internal collection exposure
- `equals()` and `hashCode()`
- Null handling
- Collection selection
- Exception handling
- AI-generated code verification

## Prompt Comparison

### Vague Prompt

```text
Create a Student class in Java.
```

This prompt does not specify:

- Fields
- Access modifiers
- Validation
- Constructors
- Getters and setters
- `equals()` and `hashCode()`
- Null handling

### Specific Prompt

```text
Create an immutable Student Java class with private final id and name fields.
Validate id as positive and name as non-null.
Use a constructor, getters, equals(), hashCode(), and toString().
Do not expose mutable internal collections.
```

A specific prompt gives the AI clear requirements and reduces incorrect assumptions.

## AI Code Review Checklist

Review every generated class using these checks.

### 1. Encapsulation

Check whether fields are private.

Bad:

```java
public String name;
```

Better:

```java
private String name;
```

### 2. Internal Collection Exposure

Bad:

```java
public List<Student> getStudents() {
    return students;
}
```

The caller can modify the internal list.

Better:

```java
return List.copyOf(students);
```

### 3. equals() and hashCode()

If `equals()` is overridden, `hashCode()` must follow the same equality fields.

### 4. Null Handling

Check whether methods handle null inputs safely.

### 5. Collection Choice

Choose the collection based on the requirement.

Examples:

- `List` for ordered students
- `Set` for unique IDs
- `Map` for ID-based lookup

### 6. Exception Handling

Check for:

- Empty catch blocks
- Swallowed exceptions
- Incorrect exception types
- Missing meaningful error messages

## Practical Task

### Part 1: Student POJO

Generate a Student POJO twice:

1. Using a vague prompt.
2. Using a specific prompt.

Compare the generated code.

### Part 2: StudentService

Generate a StudentService using Copilot.

Review the code and identify at least five genuine issues.

For every issue, record:

- Issue
- Why it is a problem
- Fix
- Verification

### Part 3: Entity + Repository

Generate one additional entity and repository with Copilot.

Review both before using them.

### Part 4: AI-USAGE.md

Create an `AI-USAGE.md` file.

Record at least three AI usage entries.

Suggested format:

```text
Date:
Task:
Prompt:
AI output:
Issue found:
Fix:
Verification:
```

## Project Application

Apply AI-assisted development to the project.

Implement:

- FR7
- FR8
- One additional entity
- Repository for the entity

Review all AI-generated code before committing it.

## Acceptance Criteria

- Vague and specific prompts compared.
- Student POJO reviewed.
- StudentService reviewed.
- At least 5 genuine AI issues identified.
- All identified issues fixed.
- Entity and repository generated and reviewed.
- `AI-USAGE.md` started with at least 3 entries.
- FR7 and FR8 implemented.