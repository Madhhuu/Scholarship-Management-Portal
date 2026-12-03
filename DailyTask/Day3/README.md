# Day 3: Control Flow + Maven

## Objective

Learn Java control-flow statements and understand how Maven manages a Java project.

## Topics Covered

### Control Flow

- `if`
- `if-else`
- `switch`
- `while`
- `do-while`
- `for`
- Enhanced `for`
- `break`
- `continue`
- Input validation

### Maven

- Maven project structure
- `pom.xml`
- Project coordinates
- Dependencies
- Maven lifecycle
- Maven profiles
- `mvn clean package`

## Practical Task

Build an ATM Simulator using Java.

The program should provide:

1. Check Balance
2. Deposit
3. Withdraw
4. Mini Statement
5. Exit

The program should also:

- Validate the user's PIN.
- Allow a maximum of 3 PIN attempts.
- Use `break` after successful authentication.
- Use `continue` for invalid input.
- Use `do-while` for the ATM menu.
- Use `switch` for menu selection.
- Use an enhanced `for` loop for the mini statement.
- Prevent invalid deposits and withdrawals.
- Prevent withdrawal when the balance is insufficient.

## Maven Project Structure

```text
day-3-control-flow/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── ATMSimulator.java
└── Output.md
```

## Maven Lifecycle

Important Maven phases:

```text
validate
   ↓
compile
   ↓
test
   ↓
package
   ↓
install
```

For this task:

```bash
mvn clean package
```

## Maven Profiles

Two profiles are configured:

- `dev`
- `prod`

The profiles use different environment properties.

Run the development profile:

```bash
mvn clean package -Pdev
```

Run the production profile:

```bash
mvn clean package -Pprod
```

## Project Application

The ATM menu demonstrates the same control-flow concepts used in the Scholarship Management Portal.

For example:

- Menu selection can represent different application operations.
- `if-else` can validate eligibility and input.
- `switch` can route different actions.
- Loops can process multiple applications or documents.
- `continue` can skip invalid records.
- `break` can stop processing when a required condition is reached.

## Expected Result

- ATM menu works correctly.
- Invalid input does not crash the program.
- PIN is limited to 3 attempts.
- Deposit and withdrawal validation works.
- Mini statement is displayed.
- Maven build completes successfully.
- Dev and prod profiles work.