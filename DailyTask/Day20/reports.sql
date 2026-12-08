
-- DAY 20: SCHOLARSHIP MANAGEMENT PORTAL REPORTS
-- Database: scholarship_portal_day19

USE scholarship_portal_day19;


-- REPORT 1: Student Application Report
-- Display student, institute, scheme and application status.

SELECT
    s.student_id,
    s.full_name,
    i.institute_name,
    sc.scheme_name,
    a.application_date,
    a.status,
    a.requested_amount
FROM applications a
INNER JOIN students s
    ON a.student_id = s.student_id
INNER JOIN institutes i
    ON a.institute_id = i.institute_id
INNER JOIN schemes sc
    ON a.scheme_id = sc.scheme_id
ORDER BY a.application_id;


-- REPORT 2: Scheme-wise Application Report
-- Count applications under each scholarship scheme.

SELECT
    sc.scheme_id,
    sc.scheme_name,
    COUNT(a.application_id) AS total_applications
FROM schemes sc
LEFT JOIN applications a
    ON sc.scheme_id = a.scheme_id
GROUP BY sc.scheme_id, sc.scheme_name
ORDER BY total_applications DESC;


-- REPORT 3: Institute-wise Scholarship Report
-- Calculate total requested scholarship amount per institute.

SELECT
    i.institute_name,
    COUNT(a.application_id) AS total_applications,
    COALESCE(SUM(a.requested_amount), 0) AS total_requested_amount
FROM institutes i
LEFT JOIN applications a
    ON i.institute_id = a.institute_id
GROUP BY i.institute_id, i.institute_name
ORDER BY total_requested_amount DESC;


-- REPORT 4: Verification Summary
-- Display verification counts for each result.

SELECT
    verification_result,
    COUNT(*) AS total_records
FROM verifications
GROUP BY verification_result
ORDER BY total_records DESC;


-- REPORT 5: Scheme-wise Disbursement Report
-- Calculate total amount paid under each scholarship scheme.

SELECT
    sc.scheme_name,
    COUNT(d.disbursement_id) AS total_disbursements,
    COALESCE(
        SUM(
            CASE
                WHEN d.payment_status = 'Paid'
                THEN d.amount
                ELSE 0
            END
        ), 0
    ) AS total_paid_amount
FROM schemes sc
LEFT JOIN applications a
    ON sc.scheme_id = a.scheme_id
LEFT JOIN disbursements d
    ON a.application_id = d.application_id
GROUP BY sc.scheme_id, sc.scheme_name
ORDER BY total_paid_amount DESC;


-- BONUS REPORT:
-- Find applications that have no verification record.

SELECT
    a.application_id,
    s.full_name,
    a.status
FROM applications a
INNER JOIN students s
    ON a.student_id = s.student_id
LEFT JOIN verifications v
    ON a.application_id = v.application_id
WHERE v.verification_id IS NULL;
