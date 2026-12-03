# Day 5: Inheritance & Polymorphism + Branching & Merging

## Objective

Understand inheritance, interfaces and polymorphism in Java. Practice Git branching, merging, conflict resolution and rebase.

## Topics Covered

### Java

- Abstract classes
- Interfaces
- Inheritance
- Method overloading
- Method overriding
- `@Override`
- Runtime polymorphism
- Interface-based programming

### Git

- Branches
- Feature branches
- Fast-forward merge
- Three-way merge
- Merge conflicts
- Conflict resolution
- Rebase

## Practical Task

Create a payment hierarchy with:

- Abstract `Payment` class
- `CardPayment`
- `UPIPayment`
- `CashPayment`
- `Refundable` interface

The payment classes should demonstrate method overriding and runtime polymorphism.

The `Payment` class should also demonstrate method overloading.

## Payment Structure

```text
Payment
├── CardPayment
├── UPIPayment
└── CashPayment

Refundable
├── CardPayment
└── UPIPayment
```

## Git Task

Create a feature branch:

```bash
git switch -c feature/payment
```

Commit the payment implementation:

```bash
git add .
git commit -m "Add payment hierarchy"
```

Merge the feature branch:

```bash
git switch main
git merge feature/payment
```

## Merge Conflict Task

Create two branches that modify the same line.

Merge one branch into the other and resolve the conflict manually.

After resolving:

```bash
git add .
git commit -m "Resolve payment merge conflict"
```

## Rebase Task

Create another feature branch and rebase it onto `main`:

```bash
git switch feature/payment
git rebase main
```

## Project Application

The Scholarship Management Portal can use the same concepts for:

- Role hierarchy
- Base entity
- Strategy interfaces
- Different eligibility strategies
- Different document validation strategies

Interfaces allow the application logic to depend on behavior rather than a specific implementation.

## Expected Result

- Payment hierarchy works correctly.
- Interface is implemented by required classes.
- Method overloading and overriding are demonstrated.
- Runtime polymorphism works.
- Feature branch is merged into `main`.
- A merge conflict is resolved successfully.
- A feature branch is rebased onto `main`.