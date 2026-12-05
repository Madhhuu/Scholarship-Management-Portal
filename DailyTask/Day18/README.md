
# Day 18: Relational Database Concepts

## Objective
To understand relational database concepts, keys, relationships, normalization, and the differences between RDBMS and NoSQL databases.

## Topics Covered
- Relational Database Management System (RDBMS)
- Database tables and relationships
- Primary Key, Candidate Key, and Foreign Key
- One-to-One (1:1) relationship
- One-to-Many (1:N) relationship
- Many-to-Many (M:N) relationship
- Database normalization: 1NF, 2NF, and 3NF
- Data anomalies
- RDBMS vs NoSQL

## 1. Database Keys

| Key | Description |
|---|---|
| Primary Key | Uniquely identifies each record in a table |
| Candidate Key | A column or set of columns that can uniquely identify a record |
| Foreign Key | Connects one table to another table |

## 2. Database Relationships

- **One-to-One (1:1):** One record in a table is related to one record in another table.
- **One-to-Many (1:N):** One record in a table is related to multiple records in another table.
- **Many-to-Many (M:N):** Multiple records in one table are related to multiple records in another table. A junction table resolves this relationship.

## 3. Database Normalization

Normalization organizes data to reduce duplication and improve consistency.

### First Normal Form (1NF)
- Each column contains atomic values.
- No multiple values in a single cell.
- Each row is unique.

### Second Normal Form (2NF)
- Must satisfy 1NF.
- Every non-key attribute must depend on the complete primary key.
- Removes partial dependency.

### Third Normal Form (3NF)
- Must satisfy 2NF.
- No transitive dependency.
- Non-key attributes must depend only on the primary key.

## 4. Data Anomalies

- **Insertion Anomaly:** Difficulty inserting data without additional information.
- **Update Anomaly:** The same information must be updated in multiple places.
- **Deletion Anomaly:** Deleting one record unintentionally removes other useful information.

## 5. College Registration Database

The original registration data contains student, course, faculty, and fee details in one table.

To normalize the data, it is divided into four tables:

1. STUDENT
   - StudentID (Primary Key)
   - StudentName

2. FACULTY
   - FacultyID (Primary Key)
   - FacultyName

3. COURSE
   - CourseID (Primary Key)
   - CourseName
   - FacultyID (Foreign Key)
   - Fee

4. REGISTRATION
   - StudentID (Primary Key, Foreign Key)
   - CourseID (Primary Key, Foreign Key)

The REGISTRATION table uses a composite primary key consisting of StudentID and CourseID.

## 6. Project ER Diagram: Scholarship Management Portal

The following entities represent a proposed database design for the Scholarship Management Portal.

### Entities
- STUDENT
- INSTITUTE
- SCHEME
- APPLICATION
- DOCUMENT
- VERIFICATION
- DISBURSEMENT

### Relationships
- One student can submit multiple applications.
- One scheme can have multiple applications.
- One institute can be associated with multiple applications.
- One application can contain multiple documents.
- One application can have multiple verification records.
- One application can have zero or one disbursement record.

### ER Diagram

```mermaid
erDiagram
    STUDENT ||--o{ APPLICATION : submits
    SCHEME ||--o{ APPLICATION : receives
    INSTITUTE ||--o{ APPLICATION : verifies
    APPLICATION ||--o{ DOCUMENT : contains
    APPLICATION ||--o{ VERIFICATION : has
    APPLICATION ||--o| DISBURSEMENT : receives
```

### Primary and Foreign Keys

| Entity | Primary Key | Foreign Keys |
|---|---|---|
| STUDENT | StudentID | None |
| INSTITUTE | InstituteID | None |
| SCHEME | SchemeID | None |
| APPLICATION | ApplicationID | StudentID, SchemeID, InstituteID |
| DOCUMENT | DocumentID | ApplicationID |
| VERIFICATION | VerificationID | ApplicationID |
| DISBURSEMENT | DisbursementID | ApplicationID |

## 7. RDBMS vs NoSQL

| RDBMS | NoSQL |
|---|---|
| Stores data in tables | Stores data in flexible formats |
| Uses structured schemas | Supports flexible schemas |
| Uses SQL | Uses different query methods |
| Supports relationships using keys | Often uses documents, key-value pairs, or graphs |
| Suitable for structured data | Suitable for flexible or large-scale data |

## 8. Java Program

The `RelationalDatabaseConcepts.java` program demonstrates:
- Sample college registration data.
- Normalized database tables.
- Database keys and relationships.
- Normalization concepts.
- Scholarship Management Portal entities.
- RDBMS and NoSQL differences.

### How to Run

```bash
javac RelationalDatabaseConcepts.java
java RelationalDatabaseConcepts
```

## 9. Files Included

- `RelationalDatabaseConcepts.java` - Java program demonstrating database concepts.
- `README.md` - Documentation of the task.
- `Output.md` - Program execution output.

## Conclusion

This task helped me understand relational database design, database keys, relationships, and normalization up to 3NF. I also designed a proposed ER diagram for the Scholarship Management Portal and learned when to use RDBMS and NoSQL databases.

**Note:** The Scholarship Management Portal ER diagram is a proposed design. Verify it against the project's official Core DB Entities list before treating it as the final database schema.
