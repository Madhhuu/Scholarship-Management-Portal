# Day 3 Output

## ATM Simulator

The ATM Simulator was successfully implemented.

### Sample Execution

```text
Enter your PIN: 1234
PIN verified successfully.

===== ATM MENU =====
1. Check Balance
2. Deposit
3. Withdraw
4. Mini Statement
5. Exit
Enter your choice: 1

Current Balance: ₹10000.00

===== ATM MENU =====
1. Check Balance
2. Deposit
3. Withdraw
4. Mini Statement
5. Exit
Enter your choice: 2

Enter deposit amount: 2000
₹2000.00 deposited successfully.

===== ATM MENU =====
1. Check Balance
2. Deposit
3. Withdraw
4. Mini Statement
5. Exit
Enter your choice: 3

Enter withdrawal amount: 1500
₹1500.00 withdrawn successfully.

===== ATM MENU =====
1. Check Balance
2. Deposit
3. Withdraw
4. Mini Statement
5. Exit
Enter your choice: 4

===== MINI STATEMENT =====
- ATM Card Transaction
- Account Balance Updated
- Transaction Completed

===== ATM MENU =====
1. Check Balance
2. Deposit
3. Withdraw
4. Mini Statement
5. Exit
Enter your choice: 5

Thank you for using the ATM.
```

## Invalid Input Test

```text
Enter your PIN: 1111
Invalid PIN.
Please try again.

Enter your PIN: 2222
Invalid PIN.
Please try again.

Enter your PIN: 3333
Invalid PIN.
Maximum attempts reached.
Account locked.
```

## Maven Build

Command:

```bash
mvn clean package
```

Expected result:

```text
BUILD SUCCESS
```

## Maven Profiles

Development:

```bash
mvn clean package -Pdev
```

Production:

```bash
mvn clean package -Pprod
```

Both profiles should complete successfully.

## Concepts Demonstrated

- `if-else`
- `switch`
- `while`
- `do-while`
- Enhanced `for`
- `break`
- `continue`
- Input validation
- Maven project structure
- `pom.xml`
- Maven lifecycle
- Maven profiles

## Result

The ATM Simulator was implemented successfully using Java control-flow statements. The application handles invalid input without crashing and limits PIN attempts to three. The application was converted into a Maven project and packaged successfully.