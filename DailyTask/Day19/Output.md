Day 19: Output
Execution Order
Run these files in MySQL 8.0 or later:
1. schema.sql
2. seed.sql
3. queries.sql
Expected Database
The database scholarship_portal_day19 is created with seven tables:
- students
- institutes
- schemes
- applications
- documents
- verifications
- disbursements
Verify Row Counts
Run:
USE scholarship_portal_day19;

SELECT 'students' AS table_name, COUNT(*) AS total_rows FROM students
UNION ALL SELECT 'institutes', COUNT(*) FROM institutes
UNION ALL SELECT 'schemes', COUNT(*) FROM schemes
UNION ALL SELECT 'applications', COUNT(*) FROM applications
UNION ALL SELECT 'documents', COUNT(*) FROM documents
UNION ALL SELECT 'verifications', COUNT(*) FROM verifications
UNION ALL SELECT 'disbursements', COUNT(*) FROM disbursements;
Expected result: every table contains 20 rows.
Query Checks
- Query 3 returns names beginning with A.
- Query 4 returns students with a NULL phone number.
- Query 5 filters schemes by salary-like amount range and sorts descending.
- Query 9 returns at most five applications.
- Query 12 returns paid disbursements sorted by amount descending.
Transaction Check
The UPDATE and DELETE practice statements end with ROLLBACK, so the test changes are undone.
Note
This file describes expected checks. Actual displayed rows depend on the MySQL client and the query results.