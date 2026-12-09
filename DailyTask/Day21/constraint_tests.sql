(application_id, student_id, institute_id, scheme_id,
 application_date, requested_amount)
VALUES (9003, 1, 1, 1, '2026-12-09', 12000);

SELECT application_id, status
FROM applications
WHERE application_id = 9003;

DELETE FROM applications WHERE application_id = 9003;

-- 11. ON DELETE CASCADE test.
-- Create isolated test records. These IDs do not overlap with Day19 seed data.
INSERT INTO students
(student_id, full_name, email, is_active)
VALUES (9901, 'Cascade Test Student', 'cascade-test@example.com', TRUE);

INSERT INTO institutes (institute_id, institute_name, city, state)
VALUES (9901, 'Cascade Test Institute', 'Test City', 'Tamil Nadu');

INSERT INTO schemes
(scheme_id, scheme_name, provider, annual_amount, is_open)
VALUES (9901, 'Cascade Test Scheme', 'Test Provider', 10000, TRUE);

INSERT INTO applications
(application_id, student_id, institute_id, scheme_id,
 application_date, status, requested_amount)
VALUES (9901, 9901, 9901, 9901, '2026-12-09', 'Submitted', 10000);

INSERT INTO documents
(document_id, application_id, document_type, file_name, uploaded_at)
VALUES (9901, 9901, 'Test Document', 'cascade-test.pdf', NOW());

-- Expected result before delete: 1
SELECT COUNT(*) AS documents_before_delete
FROM documents
WHERE application_id = 9901;

DELETE FROM applications WHERE application_id = 9901;

-- Expected result after delete: 0, because ON DELETE CASCADE applies.
SELECT COUNT(*) AS documents_after_delete
FROM documents
WHERE application_id = 9901;

-- Clean up remaining isolated parent test rows.
DELETE FROM students WHERE student_id = 9901;
DELETE FROM institutes WHERE institute_id = 9901;
DELETE FROM schemes WHERE scheme_id = 9901;