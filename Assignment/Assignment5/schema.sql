-- Assignment 5 | MySQL 8.0+
CREATE DATABASE IF NOT EXISTS assignment5_db;
USE assignment5_db;
DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

CREATE TABLE Student (
 student_id INT PRIMARY KEY,
 student_name VARCHAR(100) NOT NULL,
 email VARCHAR(120) NOT NULL UNIQUE,
 department VARCHAR(50) NOT NULL,
 year_of_study TINYINT NOT NULL,
 CHECK (year_of_study BETWEEN 1 AND 4)
);

CREATE TABLE Course (
 course_id INT PRIMARY KEY,
 course_name VARCHAR(100) NOT NULL,
 credits TINYINT NOT NULL,
 CHECK (credits BETWEEN 1 AND 6)
);

CREATE TABLE Enrollment (
 enrollment_id INT PRIMARY KEY,
 student_id INT NOT NULL,
 course_id INT NOT NULL,
 enrollment_date DATE NOT NULL,
 marks DECIMAL(5,2),
 FOREIGN KEY (student_id) REFERENCES Student(student_id),
 FOREIGN KEY (course_id) REFERENCES Course(course_id),
 UNIQUE (student_id, course_id),
 CHECK (marks IS NULL OR marks BETWEEN 0 AND 100)
);
