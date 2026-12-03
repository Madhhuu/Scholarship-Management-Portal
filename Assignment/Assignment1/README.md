
# Assignment 1 – Functional Interfaces

## Objective

Create a Student class or record with student ID, name and marks.
Store at least ten students in a collection and use Java functional
interfaces to filter and display students who scored 50 or above.

## Implementation

The program uses a Student record containing:
- Student ID
- Student Name
- Marks

Ten student records are stored in a List collection.

## Functional Interfaces Used

### 1. Predicate
Predicate checks a condition and returns true or false.

In this program, it checks whether a student's marks are 50 or above.

### 2. Function
Function accepts a Student object and converts it into a display String.

### 3. Consumer
Consumer accepts the display String and prints it to the console.

## Stream Operations

- stream(): Creates a stream from the student collection.
- filter(): Selects students who scored 50 or above.
- map(): Converts student objects into display strings.
- forEach(): Prints each result.

## Sample Output

```text
===== PASSED STUDENTS =====
ID: 101 | Name: Arun | Marks: 85
ID: 103 | Name: Kumar | Marks: 76
ID: 104 | Name: Divya | Marks: 91
ID: 105 | Name: Rahul | Marks: 58
ID: 107 | Name: Vijay | Marks: 67
ID: 109 | Name: Karthik | Marks: 88
ID: 110 | Name: Nila | Marks: 72

Total Students: 10
```

## Execution

Compile:
```bash
javac StudentFunctionalInterfaces.java
```

Run:
```bash
java StudentFunctionalInterfaces
```

## Conclusion

This assignment demonstrates how Predicate, Function and Consumer
can be used with Java Streams to filter, transform and print student
details.
```
