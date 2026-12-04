# Assignment 3: Git Fundamentals and Collaboration

## 1. Student Record Application Output

Command:

```bash
javac Assignment/Assignment3/StudentRecord.java
java -cp Assignment/Assignment3 StudentRecord
```

Output:

```text
Student Record Application
101 - Arun - 78.0
102 - Priya - 85.0
103 - Ravi - 62.0

Search Result:
102 - Priya - 85.0
```

## 2. Feature Branch Creation

Command:

```bash
git checkout -b feature/student-search
```

Result:

```text
Switched to a new branch 'feature/student-search'
```

Feature implemented: Search a student using Student ID.

Commit:

```bash
git commit -m "Add student search feature"
```

## 3. Feature Branch Merge

Commands:

```bash
git checkout main
git merge feature/student-search
```

Result: Student search feature successfully merged into main.

## 4. Merge Conflict Demonstration

Branches:
- feature/student-heading
- feature/student-title

First branch content:

```text
Student Record Management System
```

Second branch content:

```text
Student Information System
```

Merge command:

```bash
git merge feature/student-heading
```

Result:

```text
CONFLICT (content): Merge conflict in Assignment/Assignment3/conflict-demo.txt
Automatic merge failed.
```

## 5. Conflict Resolution

Final selected content:

```text
Student Record Management System
```

Resolution commands:

```bash
git add Assignment/Assignment3/conflict-demo.txt
git commit -m "Resolve student heading merge conflict"
```

Result: Merge conflict successfully resolved.

## 6. Git Remote Operations

Check remote:

```bash
git remote -v
```

Push:

```bash
git push origin main
```

Pull:

```bash
git pull origin main
```

Result:

```text
Already up to date.
```

## 7. Git Commit History

Command:

```bash
git log --oneline --graph --all
```

This command displays the commit history, feature branches, and merge workflow.

## 8. Final Git Status

Command:

```bash
git status
```

Expected result:

```text
On branch main
Your branch is up to date with 'origin/main'.

nothing to commit, working tree clean
```

## Conclusion

The student record application was created successfully. Git branching, feature implementation, commits, merging, deliberate merge conflict creation, conflict resolution, remote connection, push, and pull operations were demonstrated.