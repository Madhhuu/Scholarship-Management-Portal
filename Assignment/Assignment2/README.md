
# Assignment 2 – Modern Java (8–21)

## Objective

Use modern Java features to process student marks, calculate
statistics, search for students safely and generate a formatted
performance report.

## Implementation

Ten student records are stored in a List collection.

## Stream Operations Used

### 1. filter()
Filters students who scored 50 or above.

### 2. count()
Counts the number of passed students.

### 3. mapToInt()
Converts Student objects into integer mark values.

### 4. max()
Finds the highest mark.

### 5. average()
Calculates the average marks of all students.

### 6. findFirst()
Finds the first student matching the given student ID.

## Optional

Optional safely handles a student search that may not return a result.

- If the student exists, their details are displayed.
- Otherwise, a Student Not Found message is displayed.

## Modern Java Features

### Record
A record provides a simple way to store student ID, name and marks.

### Switch Expression
Maps student marks to grades using a switch expression.

### Text Blocks
Creates a formatted, multi-line student performance report.

### Stream API
Processes student data using operations such as filter, count,
mapToInt, max and average.

## Grade Criteria

| Marks | Grade |
|---|---|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| 60–69 | D |
| 50–59 | E |
| Below 50 | F |

## Sample Output

```text
===== STUDENT STATISTICS =====
Total Students: 10
Passed Students: 7
Highest Mark: 91
Average Mark: 66.10

===== STUDENT SEARCH =====
Student Found: Rahul | Marks: 58

===== STUDENT GRADES =====
Arun - B
Priya - F
Kumar - C
Divya - A
Rahul - E
Meena - F
Vijay - D
Anu - F
Karthik - B
Nila - C

====================================
       STUDENT PERFORMANCE REPORT
====================================
Total Students   : 10
Passed Students  : 7
Failed Students  : 3
Highest Mark     : 91
Average Mark     : 66.10
Passing Mark     : 50
====================================

```

## Execution

Java 17 or later is required for records, text blocks and switch
expressions. Java 21 is recommended.

Compile:
```bash
javac StudentStreamReport.java
```

Run:
```bash
java StudentStreamReport
```

## Conclusion

This assignment demonstrates the Java Stream API, Optional,
records, text blocks and switch expressions for student data
processing and report generation.
```
