DROP DATABASE IF EXISTS scholarship_portal_day19;
CREATE DATABASE scholarship_portal_day19;
USE scholarship_portal_day19;

CREATE TABLE students (
 student_id INT PRIMARY KEY, full_name VARCHAR(100) NOT NULL,
 email VARCHAR(120) NOT NULL UNIQUE, phone VARCHAR(15),
 date_of_birth DATE, is_active BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE institutes (
 institute_id INT PRIMARY KEY, institute_name VARCHAR(120) NOT NULL,
 city VARCHAR(60) NOT NULL, state VARCHAR(60) NOT NULL
);
CREATE TABLE schemes (
 scheme_id INT PRIMARY KEY, scheme_name VARCHAR(120) NOT NULL,
 provider VARCHAR(100) NOT NULL, annual_amount DECIMAL(10,2) NOT NULL,
 application_deadline DATE, is_open BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE applications (
 application_id INT PRIMARY KEY, student_id INT NOT NULL,
 institute_id INT NOT NULL, scheme_id INT NOT NULL,
 application_date DATE NOT NULL, status VARCHAR(20) NOT NULL,
 requested_amount DECIMAL(10,2) NOT NULL,
 FOREIGN KEY (student_id) REFERENCES students(student_id),
 FOREIGN KEY (institute_id) REFERENCES institutes(institute_id),
 FOREIGN KEY (scheme_id) REFERENCES schemes(scheme_id),
 CHECK (status IN ('Submitted','Under Review','Approved','Rejected'))
);
CREATE TABLE documents (
 document_id INT PRIMARY KEY, application_id INT NOT NULL,
 document_type VARCHAR(50) NOT NULL, file_name VARCHAR(150) NOT NULL,
 uploaded_at DATETIME NOT NULL,
 FOREIGN KEY (application_id) REFERENCES applications(application_id)
);
CREATE TABLE verifications (
 verification_id INT PRIMARY KEY, application_id INT NOT NULL,
 verifier_name VARCHAR(100) NOT NULL, verification_result VARCHAR(20) NOT NULL,
 verified_at DATETIME, remarks VARCHAR(255),
 FOREIGN KEY (application_id) REFERENCES applications(application_id),
 CHECK (verification_result IN ('Pending','Verified','Needs Correction','Rejected'))
);
CREATE TABLE disbursements (
 disbursement_id INT PRIMARY KEY, application_id INT NOT NULL UNIQUE,
 amount DECIMAL(10,2) NOT NULL, disbursement_date DATE,
 payment_status VARCHAR(20) NOT NULL,
 FOREIGN KEY (application_id) REFERENCES applications(application_id),
 CHECK (payment_status IN ('Pending','Paid','Failed'))
);
