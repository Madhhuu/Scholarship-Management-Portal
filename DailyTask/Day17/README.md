Day 17: Java 9–21 Features, Immutable Collections & Modern APIs
Objective
Practise modern Java language features and APIs in one Java program.
Files
- ModernJavaLab.java - Main practical program.
- README.md - Project overview and execution instructions.
- Output.md - Compile command, run command and sample output.
Concepts covered
1. Records to represent data.
2. Compact constructors to validate record values.
3. Sealed interface with permits.
4. Pattern matching with switch.
5. Switch expressions.
6. Text blocks and String.formatted().
7. var for local variable type inference.
8. Immutable collections using List.of(), Set.of() and Map.of().
9. UnsupportedOperationException when attempting to modify an immutable list.
10. String methods: isBlank(), strip(), lines() and repeat().
Requirements
- JDK 21 or later.
- VS Code or another Java IDE.
How to compile and run
Open a terminal in the Day17 folder.
javac ModernJavaLab.java
java ModernJavaLab
Expected result
The program calculates the areas of three shapes, prints an invoice email, demonstrates immutable collections and modern String methods, and validates record data.