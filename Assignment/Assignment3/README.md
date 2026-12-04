# Student Record Application

## Objective
A simple Java application to store and display student records.

## Student Details
- Student ID
- Student Name
- Marks

## Features
- Store student records using ArrayList.
- Display all student records.
- Search students by ID. (To be implemented in the feature branch.)

## Technologies
- Java
- Git
- GitHub

## Git Concepts
- Repository initialization
- Branch creation
- Commit and merge
- Merge conflict resolution
- Remote repository
- Push and pull operations

## Conclusion
This project demonstrates Java programming and Git collaboration fundamentals.
## Merge Conflict Demonstration

### Branches Created
- feature/student-heading
- feature/student-title

### Conflict Description
Both branches modified the same line in conflict-demo.txt.

- First branch: Student Record Management System
- Second branch: Student Information System

### Conflict Resolution
Git reported a content merge conflict because both branches changed the same line.

I selected the incoming change, Student Record Management System, in VS Code.

I saved the resolved file, staged the changes, and committed the resolution.

### Commands Used
- git checkout -b
- git merge
- git add
- git commit

### Result
The merge conflict was successfully resolved and the changes were merged into main.