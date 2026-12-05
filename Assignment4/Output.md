# Assignment 4: Execution Output

## 1. Maven Project Creation

Created a Maven project named `Assignment4`.

**Result:** BUILD SUCCESS

## 2. Unit Testing

Executed the command:

```bash
mvn test
```

**Output:**

```text
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

## 3. Debugging

Set a breakpoint at the discount condition:

```java
if (quantity > 10) {
    discountRate = 0.10;
} else {
    discountRate = 0.05;
}
```

Used the VS Code debugger to inspect:

- price = 1000
- quantity = 10
- discountRate = 0.05

The Step Over feature helped execute the code line by line.

## 4. Maven Packaging

Executed:

```bash
mvn package
```

**Output:**

```text
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0

Building jar: target/Assignment4-1.0-SNAPSHOT.jar

BUILD SUCCESS
```

## 5. Final Result

- Maven project created successfully.
- JUnit tests executed successfully.
- Logical error identified and corrected.
- Debugging completed using VS Code.
- JAR file generated successfully.

**Assignment 4 completed successfully.**