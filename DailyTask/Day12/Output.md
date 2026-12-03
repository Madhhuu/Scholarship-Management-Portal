# Day 12 Output

## Sample Demo

```text
=== Scholarship Management Portal ===
1. Apply for Scholarship
2. Verify Application
3. View Applications
4. Exit

Enter choice: 1
Enter Student ID: 101

Available Schemes:
1 - Merit Scholarship
2 - Engineering Scholarship

Enter Scheme ID: 1

Application submitted successfully.

Application ID: 1
Student: 101 - Arun
Scheme: 1 - Merit Scholarship
Status: SUBMITTED
```

## Verification Flow

```text
=== Scholarship Management Portal ===
1. Apply for Scholarship
2. Verify Application
3. View Applications
4. Exit

Enter choice: 2
Enter Application ID: 1

Application ID: 1
Student: 101 - Arun
Scheme: 1 - Merit Scholarship
Status: SUBMITTED

Approve application? (Y/N): Y

Application status updated.

Application ID: 1
Student: 101 - Arun
Scheme: 1 - Merit Scholarship
Status: VERIFIED
```

## Error Recovery

```text
Enter choice: 1
Enter Student ID: 999

Error: Student not found.

=== Scholarship Management Portal ===
1. Apply for Scholarship
2. Verify Application
3. View Applications
4. Exit
```

The menu continues after the error.

## Core Java Concepts Used

| Concept | Implementation |
|---|---|
| Class and object | Student, Scheme, Application |
| Encapsulation | Private fields |
| Constructor | Entity initialization |
| Exception handling | try-catch |
| Custom exception | ApplicationException |
| Multi-catch | ApplicationException + IllegalArgumentException |
| Collections | Map, List |
| Generics | InMemoryRepository<T> |
| equals/hashCode | Student |
| Input validation | Student constructor |
| Console application | Scanner + menu |
| Repository pattern | InMemoryRepository |

## Assessment Checklist

- Two core flows implemented.
- Application submission works.
- Application verification works.
- Invalid input is handled.
- Custom exception is used.
- Menu recovers after errors.
- Generic repository is used.
- Collections are used.
- OOP principles are demonstrated.
- `equals()` and `hashCode()` are implemented.

## Git Tag

After final testing:

```text
git add .
git commit -m "Complete Core Java Assessment 1"
git tag v1.0-core-java
git push origin main
git push origin v1.0-core-java
```

Expected tag:

```text
v1.0-core-java
```

## Demo

Show the evaluator:

1. Application startup.
2. Scholarship application flow.
3. Application verification flow.
4. Invalid student ID.
5. Invalid application ID.
6. Error recovery.
7. Repository and collection usage.
8. Git tag.