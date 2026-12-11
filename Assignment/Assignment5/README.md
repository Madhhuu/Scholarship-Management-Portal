Assignment 5: SQL and Database
Objective
Create Student, Course and Enrollment tables. Practise filtering, joins, aggregation, normalization and transactions.
Files
- schema.sql: creates database and tables with primary keys, foreign keys and constraints.
- seed.sql: inserts 10 students, 5 courses and 15 enrollment records.
- queries.sql: WHERE, IN, BETWEEN, LIKE, INNER JOIN, LEFT JOIN, GROUP BY, HAVING, COUNT and AVG.
- transactions.sql: demonstrates COMMIT and ROLLBACK in a separate InnoDB test database.
- schema_diagram.md: ER diagram and relationship explanation.
- Output.md: expected results and screenshot checklist.
Run order in MySQL Workbench
1. Run schema.sql.
2. Run seed.sql.
3. Run queries.sql.
4. Run transactions.sql.
5. Open schema_diagram.md to view the Mermaid ER diagram.
Normalization
- 1NF: each column contains atomic values, with no repeating groups.
- 2NF: student, course and enrollment facts are separated. Non-key attributes depend on the key of their own table.
- 3NF: student details are stored in Student, course details in Course, and registration details in Enrollment. This avoids repeating student and course descriptions in each enrollment row.
Transaction behaviour
- COMMIT permanently saves the changes in the current transaction.
- ROLLBACK cancels uncommitted changes.
- The transaction demo uses InnoDB and a separate test database, so it does not modify assignment records.
- DDL statements such as CREATE TABLE can cause implicit commits in MySQL. The COMMIT and ROLLBACK demonstration therefore uses DML after table setup.
Target: MySQL 8.0+.