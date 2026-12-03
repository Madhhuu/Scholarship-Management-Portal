# Day 4: OOP Concepts + IDE & Debugging

## Objective

Understand core Java OOP concepts and practice debugging using an IDE debugger instead of `System.out.println()`.

## Topics Covered

### OOP

- Classes and objects
- Fields
- Methods
- Constructors
- Constructor overloading
- Constructor chaining using `this()`
- `this` keyword
- `super` keyword
- Static and instance members
- Encapsulation
- Access modifiers
- Packages
- `equals()`
- `hashCode()`

### Debugging

- Breakpoints
- Conditional breakpoints
- Logpoints
- Step Over
- Step Into
- Step Out
- Watch variables
- Call stack
- Hot Code Replace

## Practical Task

Create a `BankAccount` class with:

- Private fields
- Static account counter
- Three overloaded and chained constructors
- Deposit method
- Withdraw method
- Input validation
- `equals()`
- `hashCode()`

Organize the classes into:

```text
model
service
app
```

## Package Structure

```text
model
└── BankAccount.java

service
└── BankService.java

app
└── BankApplication.java
```

## OOP Concepts Demonstrated

### Encapsulation

Bank account fields are declared `private`.

Access is provided through methods such as:

```text
deposit()
withdraw()
getBalance()
```

### Constructor Chaining

Three constructors are used.

```text
BankAccount()
      ↓
BankAccount(String owner)
      ↓
BankAccount(String owner, double balance)
```

The constructors use `this()` to avoid duplicate initialization logic.

### Static vs Instance

`accountCounter` is static because it is shared by all objects.

`owner`, `accountNumber` and `balance` are instance fields because each account has its own values.

### Access Modifiers

The task demonstrates:

- `private`
- `public`
- `protected`
- package-private

## Debugging Task

A bug is intentionally introduced into `withdraw()`.

The debugger should be used to find the incorrect balance calculation.

### Debugging Steps

1. Set a breakpoint inside `withdraw()`.
2. Add a conditional breakpoint when the withdrawal amount is greater than a chosen value.
3. Start the application in debug mode.
4. Inspect `balance` and `amount` using Watch.
5. Use Step Over to execute the calculation.
6. Inspect the Call Stack.
7. Identify the incorrect statement.
8. Fix the statement.
9. Use Hot Code Replace if supported by the IDE.
10. Continue execution and verify the corrected balance.

The bug must be identified using the debugger, not `println()` statements.

## Project Application

The Scholarship Management Portal contains several main entities.

Example model classes include:

- Student
- ScholarshipScheme
- Application

These classes represent the core data of the application.

The same OOP principles used in `BankAccount` should be applied to these project entities.

## Expected Result

- Bank account fields are private.
- Constructors are overloaded and chained.
- Static and instance members are demonstrated.
- Packages organize the application.
- Deposit and withdrawal validation works.
- `equals()` and `hashCode()` are implemented.
- The planted withdrawal bug is found using the debugger.
- Debugging screenshots are captured.
- The corrected program produces the expected balance.