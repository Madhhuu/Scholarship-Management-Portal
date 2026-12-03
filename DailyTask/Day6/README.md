# Day 6: Exception Handling + AI-assisted Debugging

## Objective

Learn Java exception handling and use AI tools to understand stack traces and verify debugging suggestions.

## Topics Covered

- try-catch-finally
- `throw` vs `throws`
- Checked vs unchecked exceptions
- Custom exceptions
- Multi-catch
- Exception chaining
- `finally` block
- Reading stack traces
- AI-assisted debugging with Copilot Chat

## Key Concepts

### Checked Exception

A checked exception is checked by the compiler.

Example:
```java
class InsufficientStockException extends Exception {
}
```

The method must handle it using `try-catch` or declare it using `throws`.

### Unchecked Exception

An unchecked exception occurs at runtime.

Example:
```java
class InvalidQuantityException extends RuntimeException {
}
```

The compiler does not force you to handle it.

### throw vs throws

`throw` is used to actually throw an exception.

```java
throw new InvalidQuantityException("Invalid quantity");
```

`throws` declares that a method might throw an exception.

```java
void process() throws InsufficientStockException
```

### finally

The `finally` block is used for code that must run after the try/catch processing.

In this task, it is used for audit logging.

### Exception Chaining

Exception chaining preserves the original cause of an error.

```java
throw new Exception("Order failed", e);
```

The original exception is available through the cause.

## Practical Task

Create an `OrderProcessor` that:

1. Checks the requested quantity.
2. Throws `InvalidQuantityException` for zero or negative quantity.
3. Throws `InsufficientStockException` when stock is insufficient.
4. Uses a checked custom exception for stock problems.
5. Uses an unchecked custom exception for invalid quantity.
6. Uses multi-catch.
7. Preserves the original cause using exception chaining.
8. Uses `finally` for audit logging.
9. Recovers after an exception instead of stopping the program.

## AI-assisted Debugging

Take two stack traces and paste them into Copilot Chat.

Ask:

```text
Explain this stack trace from top to bottom.
Identify the root cause.
Suggest a fix.
```

Then verify the AI answer manually.

Record:

- AI explanation
- Correct points
- Incorrect points
- Actual root cause
- Final fix

Do not accept the AI answer without verification.

## Project Application

Add an exception package to the Scholarship Management Portal.

Suggested structure:

```text
src/
└── main/
    └── java/
        └── exception/
            ├── InvalidApplicationException.java
            └── DocumentVerificationException.java
```

Apply at least two business rules.

Example:

- Application cannot be submitted without required documents.
- Application cannot be verified after it has already been rejected.

The application menu should continue working after an error.

## Acceptance Criteria

- No empty catch blocks.
- Checked and unchecked exceptions are used correctly.
- Exception causes are preserved.
- Multi-catch is demonstrated.
- `finally` performs audit logging.
- The program recovers after errors.
- AI-generated debugging explanations are verified.