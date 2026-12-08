Day 19: CRUD Operations
Objective
Practise MySQL database creation, inserting records, updating and deleting records, and retrieving data with filtering and sorting.
Topics Covered
- CRUD: CREATE, READ, UPDATE, DELETE
- DDL vs DML
- Data types: INT, VARCHAR, DECIMAL, DATE, DATETIME, BOOLEAN
- Multi-row INSERT
- UPDATE and DELETE with WHERE
- WHERE, IN, BETWEEN, LIKE, IS NULL
- ORDER BY and LIMIT
- Transactions using START TRANSACTION, COMMIT, and ROLLBACK
Database
The scripts create a sample Scholarship Management Portal database named scholarship_portal_day19.
Tables
1. students
2. institutes
3. schemes
4. applications
5. documents
6. verifications
7. disbursements
Each table contains 20 sample rows. Foreign keys connect related tables.
Files
- schema.sql: Creates the database and tables.
- seed.sql: Inserts sample data into all tables.
- queries.sql: Contains 12 filtering/sorting questions and safe CRUD examples.
- Output.md: Expected execution checks.
How to Run
Run the SQL files in this order using MySQL Workbench or the MySQL command line:
mysql -u root -p < schema.sql
mysql -u root -p < seed.sql
mysql -u root -p < queries.sql
Safe UPDATE and DELETE
Run a SELECT using the same WHERE condition before changing or deleting data. Use a transaction so you can undo a test:
START TRANSACTION;
UPDATE students
SET phone = '9111110021'
WHERE student_id = 21;

SELECT * FROM students WHERE student_id = 21;
ROLLBACK;
Replace ROLLBACK with COMMIT only after checking and deciding to keep the change.
Completion Checklist
- [x] Database schema created.
- [x] Seven related tables created.
- [x] 20 records inserted into each table.
- [x] 12 filtering and sorting queries included.
- [x] Safe UPDATE and DELETE examples included.
Conclusion
This task practises MySQL CRUD operations, filtering, sorting, relational constraints, and transaction safety.