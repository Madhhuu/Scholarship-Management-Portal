USE scholarship_portal_day19;

-- 1. Display all students.
SELECT * FROM students;

-- 2. Find active students.
SELECT * FROM students WHERE is_active = TRUE;

-- 3. Names starting with A.
SELECT * FROM students WHERE full_name LIKE 'A%';

-- 4. Students with no phone number.
SELECT * FROM students WHERE phone IS NULL;

-- 5. Schemes with annual amount between 20000 and 35000.
SELECT * FROM schemes WHERE annual_amount BETWEEN 20000 AND 35000 ORDER BY annual_amount DESC;

-- 6. Applications for selected schemes.
SELECT * FROM applications WHERE scheme_id IN (1,3,5,7,9);

-- 7. Applications submitted in the second half of 2026.
SELECT * FROM applications WHERE application_date BETWEEN '2026-07-01' AND '2026-12-31';

-- 8. Approved or under-review applications.
SELECT * FROM applications WHERE status IN ('Approved','Under Review');

-- 9. Five highest requested amounts.
SELECT application_id, requested_amount FROM applications ORDER BY requested_amount DESC LIMIT 5;

-- 10. Institutes in Coimbatore or Chennai.
SELECT * FROM institutes WHERE city IN ('Coimbatore','Chennai') ORDER BY institute_name;

-- 11. Documents with Certificate in the type.
SELECT * FROM documents WHERE document_type LIKE '%Certificate%';

-- 12. Paid disbursements, highest amount first.
SELECT * FROM disbursements WHERE payment_status = 'Paid' ORDER BY amount DESC;

-- INSERT example.
INSERT INTO students (student_id,full_name,email,phone,date_of_birth,is_active)
VALUES (21,'Uma Devi','uma.devi@example.com','9000000021','2003-08-21',TRUE);

-- Safe UPDATE practice. ROLLBACK restores the original value.
START TRANSACTION;
UPDATE students SET phone = '9111110021' WHERE student_id = 21;
SELECT * FROM students WHERE student_id = 21;
ROLLBACK;

-- Safe DELETE practice. ROLLBACK restores the deleted row.
START TRANSACTION;
DELETE FROM students WHERE student_id = 21;
SELECT * FROM students WHERE student_id = 21;
ROLLBACK;

-- WARNING: UPDATE or DELETE without WHERE affects every row in the table.
