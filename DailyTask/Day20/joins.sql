
-- DAY 20: JOINS AND AGGREGATIONS
-- Database: scholarship_portal_day19

USE scholarship_portal_day19;

-- 1. INNER JOIN
-- Display students and their application details.

SELECT
    s.student_id,
    s.full_name,
    a.application_id,
    a.status
FROM students s
INNER JOIN applications a
    ON s.student_id = a.student_id;


-- 2. LEFT JOIN
-- Display all institutes and their applications.

SELECT
    i.institute_name,
    a.application_id,
    a.status
FROM institutes i
LEFT JOIN applications a
    ON i.institute_id = a.institute_id;


-- 3. RIGHT JOIN
-- Display all applications and their corresponding schemes.

SELECT
    sc.scheme_name,
    a.application_id,
    a.status
FROM schemes sc
RIGHT JOIN applications a
    ON sc.scheme_id = a.scheme_id;


-- 4. FULL OUTER JOIN using UNION
-- Display all applications and disbursement records.
-- MySQL does not directly support FULL OUTER JOIN.

SELECT
    a.application_id,
    a.status,
    d.amount,
    d.payment_status
FROM applications a
LEFT JOIN disbursements d
    ON a.application_id = d.application_id

UNION

SELECT
    a.application_id,
    a.status,
    d.amount,
    d.payment_status
FROM applications a
RIGHT JOIN disbursements d
    ON a.application_id = d.application_id;


-- 5. SELF JOIN
-- Example: Employee and manager relationship.
-- This is a standalone practice example.
-- Create the sample table before running this query.

CREATE TEMPORARY TABLE employees (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(100),
    manager_id INT
);

INSERT INTO employees VALUES
(1, 'Ravi', NULL),
(2, 'Hema', 1),
(3, 'Priya', 1),
(4, 'Anu', 2);

SELECT
    e.emp_name AS employee,
    m.emp_name AS manager
FROM employees e
LEFT JOIN employees m
    ON e.manager_id = m.emp_id;


-- 6. GROUP BY with COUNT
-- Count applications under each scheme.

SELECT
    sc.scheme_name,
    COUNT(a.application_id) AS total_applications
FROM schemes sc
LEFT JOIN applications a
    ON sc.scheme_id = a.scheme_id
GROUP BY sc.scheme_id, sc.scheme_name;


-- 7. SUM
-- Calculate total requested amount for each scheme.

SELECT
    sc.scheme_name,
    SUM(a.requested_amount) AS total_requested
FROM schemes sc
INNER JOIN applications a
    ON sc.scheme_id = a.scheme_id
GROUP BY sc.scheme_id, sc.scheme_name;


-- 8. AVG with HAVING
-- Find schemes whose average requested amount exceeds 20000.

SELECT
    sc.scheme_name,
    AVG(a.requested_amount) AS average_requested
FROM schemes sc
INNER JOIN applications a
    ON sc.scheme_id = a.scheme_id
GROUP BY sc.scheme_id, sc.scheme_name
HAVING AVG(a.requested_amount) > 20000;


-- 9. Customers without orders equivalent:
-- Find students who have not submitted applications.

SELECT
    s.student_id,
    s.full_name
FROM students s
LEFT JOIN applications a
    ON s.student_id = a.student_id
WHERE a.application_id IS NULL;


-- 10. COUNT(*) vs COUNT(column)
-- Compare total rows and non-NULL verification dates.

SELECT
    COUNT(*) AS total_verification_records,
    COUNT(verified_at) AS completed_verification_dates
FROM verifications;
