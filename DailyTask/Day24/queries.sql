USE scholarship_portal;

-- 1. Display all students
SELECT * FROM students;

-- 2. Display scholarships with amount greater than 30000
SELECT *
FROM scholarships
WHERE amount > 30000;

-- 3. Display applications with student names
SELECT a.application_id, s.student_name, a.status
FROM applications a
JOIN students s
ON a.student_id = s.student_id;

-- 4. Display application and scholarship details
SELECT a.application_id, sc.scholarship_name, sc.amount
FROM applications a
JOIN scholarships sc
ON a.scholarship_id = sc.scholarship_id;

-- 5. Count applications by status
SELECT status, COUNT(*) AS total
FROM applications
GROUP BY status;

-- 6. Find students with CGPA above 8.0
SELECT *
FROM students
WHERE cgpa > 8.0;

-- 7. Find the total application count
SELECT COUNT(*) AS total_applications
FROM applications;

-- 8. Find total application amount by scholarship
SELECT sc.scholarship_name, SUM(sc.amount) AS total_amount
FROM scholarships sc
JOIN applications a
ON sc.scholarship_id = a.scholarship_id
GROUP BY sc.scholarship_id, sc.scholarship_name;

-- 9. Find scholarships with more than one application
SELECT sc.scholarship_name, COUNT(*) AS application_count
FROM scholarships sc
JOIN applications a
ON sc.scholarship_id = a.scholarship_id
GROUP BY sc.scholarship_id, sc.scholarship_name
HAVING COUNT(*) > 1;

-- 10. Display verified applications
SELECT *
FROM applications
WHERE status = 'VERIFIED';

-- TRANSACTION 1: COMMIT
START TRANSACTION;

UPDATE students
SET cgpa = 8.7
WHERE student_id = 'STU001';

COMMIT;


-- TRANSACTION 2: ROLLBACK
START TRANSACTION;

UPDATE students
SET cgpa = 5.0
WHERE student_id = 'STU002';

ROLLBACK;