Student Performance Analytics and Management System
Assessment 2 - Question 1
Project Overview
The Student Performance Analytics and Management System is a Java application that stores student academic records and generates performance reports. It uses Java functional programming, Streams API, lambda expressions, method references, Optional, and CompletableFuture.
Technologies Used
- Java 8 or later
- Java Collections Framework
- Java Streams API
- Functional interfaces
- CompletableFuture
- Visual Studio Code
Project Structure
StudentPerformanceAnalytics/
├── .gitignore
├── pom.xml
├── README.md
├── Output.md
└── src/
    └── main/
        └── java/
            └── com/
                └── hcl/
                    └── studentanalytics/
                        ├── Main.java
                        └── Student.java
Student Details
The Student class stores:
- Student ID
- Student name
- Department
- Semester
- Marks in three subjects
The application includes 10 sample student records. Each subject is marked out of 100.
Features Implemented
1. Add and display 10 student records.
2. Filter students scoring above 75% using Predicate and Streams.
3. Calculate average marks using mapToDouble() and average().
4. Find the student with the highest total marks using Comparator and Optional.
5. Group students by department using Collectors.groupingBy().
6. Sort students by total marks in descending order.
7. Use Optional to handle a student search that returns no result.
8. Generate a department-wise performance report.
9. Generate a report asynchronously using CompletableFuture.
10. Use lambda expressions, method references, and an unmodifiable list.
How to Compile and Run
Open a terminal in the StudentPerformanceAnalytics project folder.
Compile
javac -d target/classes src/main/java/com/hcl/studentanalytics/*.java
If the target/classes folder does not exist, create it first.

PowerShell:
New-Item -ItemType Directory -Force target/classes
javac -d target/classes src/main/java/com/hcl/studentanalytics/*.java
Run
java -cp target/classes com.hcl.studentanalytics.Main
The project also includes a pom.xml for Maven. If Maven is installed and configured, compile with:
mvn clean compile
Marks and Percentage Calculation
Each student has three subject marks, each out of 100.
- Total marks = Subject 1 + Subject 2 + Subject 3
- Percentage = Total marks / 3
- The filter selects students whose percentage is strictly greater than 75%.
Expected Program Output
The program displays:
- All student records
- Students scoring above 75%
- Class average
- Topper details
- Students sorted by total marks
- Department-wise student groups
- Optional search result
- Department-wise average performance
- Asynchronous department performance report
Refer to Output.md for the expected results. Capture and add your actual console output screenshot for submission.
Package Name
package com.hcl.studentanalytics;
Both Main.java and Student.java use this package.