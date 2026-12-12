CREATE DATABASE scholarship_portal;
USE scholarship_portal;

CREATE TABLE students (
    student_id VARCHAR(10) PRIMARY KEY,
    student_name VARCHAR(50) NOT NULL,
    cgpa DECIMAL(3,2),
    annual_income DECIMAL(10,2)
);

CREATE TABLE scholarships (
    scholarship_id VARCHAR(10) PRIMARY KEY,
    scholarship_name VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2) NOT NULL
);

CREATE TABLE applications (
    application_id VARCHAR(10) PRIMARY KEY,
    student_id VARCHAR(10) NOT NULL,
    scholarship_id VARCHAR(10) NOT NULL,
    status VARCHAR(30) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (scholarship_id) REFERENCES scholarships(scholarship_id)
);
-- NORMALISATION

-- 1NF:
-- Each column contains atomic values.
-- Each student has a unique student_id.

-- 2NF:
-- Every non-key attribute depends on the complete primary key.
-- Student and scholarship details are stored in separate tables.

-- 3NF:
-- No transitive dependencies.
-- Student details are stored only in students.
-- Scholarship details are stored only in scholarships.

-- CONSTRAINTS:
-- PRIMARY KEY uniquely identifies each record.
-- FOREIGN KEY maintains relationships between tables.
-- NOT NULL prevents empty values.