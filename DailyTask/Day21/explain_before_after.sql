-- DAY 21: EXPLAIN before and after a composite index
USE scholarship_portal_day19;

-- Query being tested:
-- Find approved applications from a date onwards, ordered by date.

-- STEP 1: Run this first to capture the BASELINE plan.
-- If the index already exists, drop it before the baseline:
-- DROP INDEX idx_applications_status_date ON applications;

EXPLAIN
SELECT application_id, student_id, application_date, requested_amount
FROM applications
WHERE status = 'Approved'
  AND application_date >= '2026-01-01'
ORDER BY application_date;

-- Take screenshot: EXPLAIN BEFORE INDEX.

-- STEP 2: Create the composite index.
-- CREATE INDEX idx_applications_status_date
--     ON applications(status, application_date);

-- STEP 3: Run the same EXPLAIN again after creating the index.
EXPLAIN
SELECT application_id, student_id, application_date, requested_amount
FROM applications
WHERE status = 'Approved'
  AND application_date >= '2026-01-01'
ORDER BY application_date;

-- Take screenshot: EXPLAIN AFTER INDEX.

-- Another query supported by the second composite index.
EXPLAIN
SELECT scheme_id, COUNT(*) AS application_count
FROM applications
WHERE scheme_id = 1
  AND status = 'Approved'
GROUP BY scheme_id;

SHOW INDEX FROM applications;
ANALYZE TABLE applications;

-- Compare type, possible_keys, key, rows and Extra in the EXPLAIN output.
-- Day19 has a small sample (20 application rows), so MySQL might choose
-- a table scan even when an index exists. Use a larger test dataset for
-- a meaningful performance comparison. Do not claim improvement unless
-- the EXPLAIN plan or measured runtime supports it.
