Assignment 5: Expected Outputs
Run the scripts in MySQL Workbench and capture actual result-grid screenshots. The values below are expected from the supplied sample data.
Record counts
Table	Rows
Student	10
Course	5
Enrollment	15


Filtering queries
- WHERE department = 'ECE': Ananya, Charan, Gokul.
- IN ('ECE','CSE'): 6 students.
- BETWEEN 2 AND 4: 8 students.
- LIKE 'A%': Ananya.
JOIN queries
- INNER JOIN returns 15 student-course enrollment rows.
- LEFT JOIN retains every student. The supplied seed data has at least one enrollment for each student, so it also returns 15 rows.
Course-wise report
Course	Students	Average marks
Database Management Systems	3	85.00
Java Programming	3	82.33
Computer Networks	3	79.00
Digital Electronics	3	85.00
Python Programming	3	86.00


HAVING condition: at least 3 students and average marks >= 80. Expected courses: Database Management Systems, Java Programming, Digital Electronics and Python Programming.
Transaction results
COMMIT:
- Initial A = 2000, B = 1000.
- After transferring 500 and committing: A = 1500, B = 1500.
ROLLBACK:
- A is temporarily reduced to 1200 inside the transaction.
- After ROLLBACK, A returns to 1500. B remains 1500.
Normalization summary
- 1NF: atomic values and no repeating groups.
- 2NF: attributes depend on the key of their own entity table.
- 3NF: student, course and enrollment details are stored separately, reducing duplication and update anomalies.
Screenshot checklist
- [ ] Student table showing 10 records
- [ ] Course table showing 5 records
- [ ] Enrollment records
- [ ] WHERE, IN, BETWEEN and LIKE results
- [ ] INNER JOIN result
- [ ] LEFT JOIN result
- [ ] GROUP BY and HAVING course report
- [ ] COMMIT result
- [ ] ROLLBACK result
- [ ] ER diagram