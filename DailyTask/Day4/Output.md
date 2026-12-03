# Day 4 Output

## Bank Account Output

After fixing the withdrawal bug, the program produced:

```text
===== BANK ACCOUNT =====
Account Number : 1
Owner          : Hema
Balance        : ₹10000.00

Depositing ₹2000...
₹2000.00 deposited successfully.
Account Number : 1
Owner          : Hema
Balance        : ₹12000.00

Withdrawing ₹1500...
₹1500.00 withdrawn successfully.
Account Number : 1
Owner          : Hema
Balance        : ₹10500.00
```

## Other Accounts

```text
===== OTHER ACCOUNTS =====
Account Number : 2
Owner          : Priya
Balance        : ₹0.00

Account Number : 3
Owner          : Unknown
Balance        : ₹0.00
```

## Equals and HashCode

```text
===== EQUALS / HASHCODE =====
account1 equals account2: false
account1 hashCode: <generated hash value>
```

## Debugging Task

A bug was intentionally introduced into the `withdraw()` method.

Incorrect statement:

```java
balance += amount;
```

The debugger was used to inspect:

```text
balance
amount
```

The incorrect balance calculation was identified using a breakpoint and Watch.

The statement was corrected to:

```java
balance -= amount;
```

## Debugging Evidence

Capture screenshots showing:

1. Breakpoint inside `withdraw()`.
2. Conditional breakpoint.
3. Watch window showing `balance` and `amount`.
4. Call Stack.
5. Incorrect balance during debugging.
6. Correct balance after fixing the bug.

## OOP Concepts Demonstrated

- Encapsulation
- Private fields
- Constructors
- Constructor overloading
- Constructor chaining
- `this`
- Static members
- Instance members
- Access modifiers
- Packages
- `equals()`
- `hashCode()`

## Result

The Bank Account application was implemented using core OOP concepts. The withdrawal bug was identified using the IDE debugger and corrected. The final application produced the expected account balance.