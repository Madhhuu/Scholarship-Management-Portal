# Day 2: Language Fundamentals + Git Fundamentals

## Objective

Understand Java language fundamentals and practice the basic Git workflow used to manage project changes.

## Topics Covered

### Java Fundamentals
- Primitive data types
- Variables and constants
- Arrays
- Operators
- Operator precedence
- Type casting
- Widening conversion
- Narrowing conversion
- Integer overflow
- Floating-point precision
- Ternary operator

### Git Fundamentals
- Working directory
- Staging area
- Local repository
- Remote repository
- `git init`
- `git add`
- `git commit`
- `git push`
- `git pull`
- `.gitignore`
- SSH authentication

## Git Workflow

```text
Working Directory
       ↓
    git add
       ↓
Staging Area
       ↓
   git commit
       ↓
Local Repository
       ↓
    git push
       ↓
Remote Repository
```

## Practical Task

Create a Monthly Usage Analyser using Java.

The program should:

- Store usage data for 12 months using an `int[]`.
- Define slab values as constants.
- Calculate total usage.
- Calculate average usage.
- Find maximum usage.
- Find minimum usage.
- Cast the average to the required type.
- Assign a character grade using the ternary operator.
- Demonstrate integer overflow and fix it using `long`.
- Use a 2-D array to represent usage for 3 houses.
- Avoid magic numbers by storing business rules in a `Constants` class.

## Java Implementation

The implementation contains:

```text
MonthlyUsageAnalyser.java
Constants.java
```

`Constants.java` stores business rules and fixed values.

`MonthlyUsageAnalyser.java` performs the calculations using arrays, operators, casting and conditional expressions.

## Git Task

Create a GitHub repository for the task.

Initialize the local repository and connect it to GitHub using SSH.

Commands:

```bash
git init
git add .
git commit -m "Add monthly usage analyser"
git branch -M main
git remote add origin <SSH-REPOSITORY-URL>
git push -u origin main
```

Make at least 3 meaningful commits.

Example:

```bash
git add .
git commit -m "Add usage analyser"

git add .
git commit -m "Add constants and sample data"

git add .
git commit -m "Add project documentation"
```

## .gitignore

The repository should ignore build artifacts and unnecessary generated files.

Example:

```text
*.class
target/
out/
.idea/
.vscode/
```

## Project Application

The same practice is applied to the Scholarship Management Portal.

Business rules should be stored as constants instead of repeatedly writing numeric values throughout the application.

Example:

```text
MAX_DOCUMENTS
MINIMUM_ELIGIBILITY_SCORE
APPLICATION_LIMIT
```

This improves readability and reduces magic numbers.

## Expected Learning

After completing this task:

- Understand Java primitive data types.
- Use 1-D and 2-D arrays.
- Understand widening and narrowing casts.
- Identify integer overflow.
- Use `long` when a larger integer range is required.
- Understand floating-point precision.
- Use constants for business rules.
- Understand the Git working directory, staging area and repository.
- Push code to GitHub using SSH.
- Maintain a clean repository using `.gitignore`.
- Create at least 3 meaningful Git commits.