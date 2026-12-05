Day 18: Program Output
Run:
javac RelationalDatabaseConcepts.java
java RelationalDatabaseConcepts
Output:
DAY 18: RELATIONAL DATABASE CONCEPTS
====================================

1. FLAT COLLEGE_REGISTRATIONS DATA
Student | Course | Faculty | Fee
Anu     | Java   | Kumar   | 5000
Anu     | SQL    | Priya   | 4000
Bala    | Java   | Kumar   | 5000
Problem: student, course, faculty and fee details repeat.

2. NORMALIZED TABLES (3NF)
STUDENT(StudentID PK, StudentName)
1 | Anu
2 | Bala
FACULTY(FacultyID PK, FacultyName)
10 | Kumar
11 | Priya
COURSE(CourseID PK, CourseName, FacultyID FK, Fee)
101 | Java | Faculty 10 | 5000.0
102 | SQL | Faculty 11 | 4000.0
REGISTRATION(StudentID PK/FK, CourseID PK/FK)
1 | 101
1 | 102
2 | 101

3. KEYS AND RELATIONSHIPS
Primary key: uniquely identifies each row.
Candidate key: minimal column set that can identify each row.
Foreign key: references a key in another table.
Student to Registration: 1:N
Course to Registration: 1:N
Student to Course: M:N, resolved using REGISTRATION.
1:1 example: one person has one passport record.

4. NORMALIZATION: 1NF -> 2NF -> 3NF
1NF: each cell contains one atomic value; remove repeating groups.
2NF: in 1NF, and every non-key attribute depends on the whole candidate key.
3NF: in 2NF, and no non-key attribute depends transitively on a key.
Update anomaly: repeated faculty data must be updated in many rows.
Insert anomaly: course details cannot be stored independently.
Delete anomaly: deleting a registration might remove the only course details.

5. SCHOLARSHIP MANAGEMENT PORTAL ER DESIGN
STUDENT 1 ----- N APPLICATION
SCHEME 1 ------- N APPLICATION
INSTITUTE 1 ---- N APPLICATION
APPLICATION 1 -- N DOCUMENT
APPLICATION 1 -- N VERIFICATION
APPLICATION 1 -- 0..1 DISBURSEMENT
STUDENT(StudentID PK, Name, Email UNIQUE)
INSTITUTE(InstituteID PK, InstituteName)
SCHEME(SchemeID PK, SchemeName)
APPLICATION(ApplicationID PK, StudentID FK, SchemeID FK, InstituteID FK, Status)
DOCUMENT(DocumentID PK, ApplicationID FK, DocumentType)
VERIFICATION(VerificationID PK, ApplicationID FK, VerifierName, Result)
DISBURSEMENT(DisbursementID PK, ApplicationID FK UNIQUE, Amount)

6. RDBMS VS NOSQL
RDBMS: structured data, fixed schema, joins and strong relationships.
Examples: banking, student records, scholarship applications.
NoSQL: flexible schema and document/key-value/graph data models.
Examples: varied product catalogs, event logs and caching.

END OF DAY 18 DEMONSTRATION