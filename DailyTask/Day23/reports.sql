USE scholarship_portal;

-- Report 1: Application details
SELECT
    a.application_id,
    s.student_name,
    sc.scholarship_name,
    a.status
FROM applications a
JOIN students s
    ON a.student_id = s.student_id
JOIN scholarships sc
    ON a.scholarship_id = sc.scholarship_id;

-- Report 2: Applications grouped by status
SELECT
    status,
    COUNT(*) AS total_applications
FROM applications
GROUP BY status;

-- Report 3: Total scholarship amount by scheme
SELECT
    sc.scholarship_name,
    COUNT(a.application_id) AS total_applications,
    SUM(sc.amount) AS total_amount
FROM scholarships sc
JOIN applications a
    ON sc.scholarship_id = a.scholarship_id
GROUP BY sc.scholarship_id, sc.scholarship_name;