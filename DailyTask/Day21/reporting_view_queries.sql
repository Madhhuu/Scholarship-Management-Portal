-- DAY 21: Reporting queries using the reporting view
USE scholarship_portal_day19;

-- 1. Complete application report.
SELECT *
FROM vw_application_report
ORDER BY application_date DESC;

-- 2. Approved applications.
SELECT application_id, student_name, scheme_name, requested_amount
FROM vw_application_report
WHERE application_status = 'Approved';

-- 3. Scheme-wise application count and requested amount.
SELECT
    scheme_name,
    COUNT(*) AS total_applications,
    SUM(requested_amount) AS total_requested_amount
FROM vw_application_report
GROUP BY scheme_name
ORDER BY total_requested_amount DESC;

-- 4. Payment status summary.
SELECT
    payment_status,
    COUNT(*) AS payment_count,
    SUM(disbursed_amount) AS total_disbursed
FROM vw_application_report
GROUP BY payment_status;
