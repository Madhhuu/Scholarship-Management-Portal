# Assignment 4: Maven, IDE, and Debugging

## 1. Student Details
- Name: Hema Priya S
- Department: Electronics and Communication Engineering
- Training: HCL Java Training
- Assignment: 4

## 2. Problem Statement
Create a Maven Java project, add an external dependency, execute Maven lifecycle phases, debug a logical defect using breakpoints and variable inspection, and analyse test results.

## 3. Approach
- Created a Maven project using the standard directory structure.
- Added JUnit 5 as an external dependency for unit testing.
- Implemented a Discount Calculator.
- Introduced an intentional logical defect.
- Used VS Code breakpoints and variable inspection to identify the defect.
- Corrected the condition and executed the tests again.

## 4. Implementation
- Main file: App.java
- Test file: AppTest.java
- Dependency: JUnit Jupiter 5
- Build file: pom.xml

## 5. Debugging Report

Initial condition:
`if (quantity >= 10)`

Expected result for 10 items: Rs. 950.

Actual result: Rs. 900.

Variable inspection showed:
- price = 1000
- quantity = 10
- discountRate = 0.10

Root cause: The condition used `>= 10`, which incorrectly applied a 10% discount to exactly 10 items.

Correction:
`if (quantity > 10)`

After correction, both test cases passed.

## 6. Output and Test Evidence
- Initial test: 1 failure.
- Corrected test: 2 tests passed.
- Maven compile: BUILD SUCCESS.
- Maven test: BUILD SUCCESS.
- Maven package: BUILD SUCCESS.
- JAR generated successfully.

## 7. Learning Reflection
I learned how to create a Maven project, manage external dependencies, execute Maven lifecycle phases, use breakpoints, inspect variables, identify logical defects, and correct errors using debugging tools.