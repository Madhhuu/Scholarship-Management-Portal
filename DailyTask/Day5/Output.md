# Day 5 Output

## Program Execution

Command:

```bash
javac PaymentDemo.java
java PaymentDemo
```

Output:

```text
Card Payment: ₹1000.0
UPI Payment: ₹500.0
Cash Payment: ₹300.0
Payment: ₹1000.0 - Online Purchase
Card Refund: ₹200.0
```

## Concepts Demonstrated

- Abstract class: `Payment`
- Interface: `Refundable`
- Inheritance
- Method overriding
- Method overloading
- Runtime polymorphism
- `@Override`
- Interface-based programming

## Git Output

Feature branch created:

```bash
git switch -c feature/payment
```

Feature committed:

```bash
git add .
git commit -m "Add payment hierarchy"
```

Feature merged into `main`:

```bash
git switch main
git merge feature/payment
```

A merge conflict was created by modifying the same file in two branches. The conflict was resolved manually and committed.

Rebase was performed using:

```bash
git switch feature/payment
git rebase main
```

## Evidence

Capture screenshots of:

1. Payment program output.
2. Git branches.
3. Merge conflict.
4. Resolved conflict.
5. Successful merge.
6. Successful rebase.
7. Pull Request showing the feature branch.

## Result

The payment hierarchy was implemented using inheritance, abstraction, interfaces and polymorphism. Git branching, merging, conflict resolution and rebase were also practiced successfully.