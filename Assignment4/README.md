# Assignment 4: Maven Build and Debugging

## Project Overview

This project demonstrates Java application development using Maven. It implements a discount calculator and uses JUnit 5 to test the application.

## Objectives

- Create a Maven project.
- Understand the Maven project structure.
- Add JUnit 5 as a testing dependency.
- Write unit tests using JUnit.
- Debug a logical error using Visual Studio Code.
- Build the project and generate a JAR file.

## Project Structure

```text
Assignment4/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/com/hcl/
│   │       └── App.java
│   └── test/
│       └── java/com/hcl/
│           └── AppTest.java
├── README.md
└── Output.md
```

## Application Description

The application calculates the final price after applying a discount.

Discount rules:

- Quantity greater than 10: 10% discount.
- Quantity of 10 or less: 5% discount.

## Technologies Used

- Java
- Apache Maven
- JUnit 5
- Visual Studio Code

## Testing

Two unit tests are implemented:

1. `shouldGiveFivePercentDiscountForTenItems()`
2. `shouldGiveTenPercentDiscountForMoreThanTenItems()`

Both tests verify the discount calculation.

## Debugging

A breakpoint was placed on the discount condition in `App.java`.

VS Code debugging features used:

- Breakpoints
- Step Over
- Variables
- Call Stack

The logical condition was corrected to apply the 10% discount only when quantity is greater than 10.

## Maven Commands

Run these commands from the Assignment4 directory:

```bash
mvn test
mvn package
```

## Result

The application was tested successfully. Both unit tests passed, and Maven generated the JAR file.