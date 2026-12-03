# Day 11 Output

## Program Output

```text
All Students:
101 - Arun - [Java, SQL]
102 - Divya - [Python]

Find Student 101:
101 - Arun - [Java, SQL]

Safe Course List:
[Java, SQL]
```

## AI Review Table

| No. | AI Issue | Why It Is a Problem | Fix |
|---|---|---|---|
| 1 | Public fields | Breaks encapsulation | Make fields private |
| 2 | Internal list returned directly | Caller can modify internal state | Return `List.copyOf()` |
| 3 | Missing null validation | Invalid data can enter the object | Validate inputs |
| 4 | `equals()` without `hashCode()` | HashMap and HashSet behavior can become inconsistent | Override both |
| 5 | Wrong collection choice | Data operations become inefficient or incorrect | Select collection based on requirement |
| 6 | Empty catch block | Hides errors | Handle or report the exception |

## Review Notes

### Issue 1: Encapsulation

Generated code should not expose fields directly.

Fixed using:

```java
private final int id;
private final String name;
```

### Issue 2: Internal Collection

Returning the original list exposes internal state.

Fixed using:

```java
return List.copyOf(courses);
```

### Issue 3: Null Handling

Student names and courses are validated before use.

### Issue 4: equals/hashCode

Both methods use the student ID.

Therefore, equal students have the same hash code.

### Issue 5: Collection Choice

`HashMap<Integer, Student>` is used because students need ID-based lookup.

### Issue 6: Exception Handling

The implementation does not silently ignore errors.

Invalid input produces a meaningful `IllegalArgumentException`.

## AI-USAGE.md Entries

### Entry 1

```text
Task:
Generate a Student POJO.

Prompt:
Create a Student class in Java.

Issue found:
The generated class did not define validation or equality behavior.

Fix:
Added private fields, validation, equals(), hashCode(), and toString().

Verification:
Compiled and tested the class.
```

### Entry 2

```text
Task:
Generate StudentService.

Prompt:
Create a service for managing students.

Issue found:
The generated service returned its internal collection directly.

Fix:
Returned an immutable copy using List.copyOf().

Verification:
Tested the returned collection.
```

### Entry 3

```text
Task:
Generate student lookup logic.

Prompt:
Create a method to find a student by ID.

Issue found:
The generated implementation used a List and performed a linear search.

Fix:
Changed the storage structure to HashMap<Integer, Student>.

Verification:
Tested lookup using student ID.
```

## Acceptance Check

- Vague prompt tested.
- Specific prompt tested.
- Student POJO reviewed.
- StudentService reviewed.
- At least five AI issues identified.
- Issues fixed and verified.
- Collection choice justified.
- equals/hashCode implemented.
- Internal collection protected.
- AI-USAGE.md started with three entries.