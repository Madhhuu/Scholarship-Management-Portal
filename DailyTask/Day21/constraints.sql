-- DAY 21: Views, Indexing and Constraints
-- Database: scholarship_portal_day19
-- Run Day19/schema.sql and Day19/seed.sql before this file.
-- MySQL 8.0.16+ is required for enforced CHECK constraints.

USE scholarship_portal_day19;

-- 1. CHECK constraints for valid positive amounts.
ALTER TABLE schemes
    ADD CONSTRAINT chk_schemes_annual_amount
    CHECK (annual_amount > 0);

ALTER TABLE applications
    ADD CONSTRAINT chk_applications_requested_amount
    CHECK (requested_amount > 0);

ALTER TABLE disbursements
    ADD CONSTRAINT chk_disbursements_amount
    CHECK (amount > 0);

-- 2. Composite UNIQUE constraint:
-- An application cannot contain the same document type twice.
ALTER TABLE documents
    ADD CONSTRAINT uq_application_document_type
    UNIQUE (application_id, document_type);

-- 3. DEFAULT values for workflow columns.
ALTER TABLE applications
    MODIFY status VARCHAR(20) NOT NULL DEFAULT 'Submitted';

ALTER TABLE verifications
    MODIFY verification_result VARCHAR(20) NOT NULL DEFAULT 'Pending';

ALTER TABLE disbursements
    MODIFY payment_status VARCHAR(20) NOT NULL DEFAULT 'Pending';

-- 4. Cascading rule for documents.
-- MySQL's default FK name for the original Day19 table is documents_ibfk_1.
-- If needed, check it with: SHOW CREATE TABLE documents;
ALTER TABLE documents
    DROP FOREIGN KEY documents_ibfk_1;

ALTER TABLE documents
    ADD CONSTRAINT fk_documents_application
    FOREIGN KEY (application_id)
    REFERENCES applications(application_id)
    ON DELETE CASCADE
    ON UPDATE CASCADE;

-- 5. Two justified composite indexes.
-- Supports reports filtering by status and application date.
CREATE INDEX idx_applications_status_date
    ON applications(status, application_date);

-- Supports scheme-wise reports filtered by application status.
CREATE INDEX idx_applications_scheme_status
    ON applications(scheme_id, status);

-- 6. Reporting view: application + student + institute + scheme + payment.
CREATE OR REPLACE VIEW vw_application_report AS
SELECT
    a.application_id,
    s.student_id,
    s.full_name AS student_name,
    i.institute_name,
    sc.scheme_name,
    a.application_date,
    a.status AS application_status,
    a.requested_amount,
    d.amount AS disbursed_amount,
    d.payment_status
FROM applications AS a
JOIN students AS s
    ON a.student_id = s.student_id
JOIN institutes AS i
    ON a.institute_id = i.institute_id
JOIN schemes AS sc
    ON a.scheme_id = sc.scheme_id
LEFT JOIN disbursements AS d
    ON a.application_id = d.application_id;

-- Check the view:
SELECT * FROM vw_application_report;
