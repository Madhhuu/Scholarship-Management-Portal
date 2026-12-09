Day 21: Views, Indexing and Constraints
Objective
Add business-rule constraints, two justified composite indexes and one reporting view to the Scholarship Management Portal database.
Database details
- Database: scholarship_portal_day19
- Target: MySQL 8.0.16+
- Prerequisite: Run Day19 schema.sql and seed.sql first.
Files
File	Purpose
constraints.sql	Adds CHECK, UNIQUE, DEFAULT, cascading FK, two indexes and one reporting view
constraint_tests.sql	Tests expected constraint failures, DEFAULT behaviour and cascading delete
explain_before_after.sql	EXPLAIN statements for index comparison
reporting_view_queries.sql	Example reports using the view
Output.md	Expected results and screenshot checklist


Run order
1. Run Day19 schema.sql.
2. Run Day19 seed.sql.
3. Run constraints.sql.
4. In constraint_tests.sql, uncomment and execute each expected-failure INSERT separately. Each should be rejected. Re-comment it before testing the next one.
5. Run the DEFAULT and CASCADE tests.
6. Run reporting_view_queries.sql.
7. Follow the steps in explain_before_after.sql and capture both EXPLAIN screenshots.
Business rules added
- Scheme annual amount must be positive.
- Application requested amount must be positive.
- Disbursement amount must be positive.
- The same document type cannot be added twice to one application.
- Application status defaults to Submitted.
- Verification result defaults to Pending.
- Payment status defaults to Pending.
- Deleting an application deletes its associated documents.
- Updating an application ID updates the related document foreign key.
Existing rules retained from Day19
- Primary keys identify records.
- Student name and email are NOT NULL.
- Student email is UNIQUE.
- Foreign keys connect applications to students, institutes and schemes.
- Foreign keys connect documents, verifications and disbursements to applications.
- CHECK constraints restrict application, verification and payment statuses.
- is_active and is_open already have DEFAULT TRUE.
Indexes and justification
1. idx_applications_status_date (status, application_date)
   - Supports reports filtered by application status and date range.
   - Equality condition on status comes before the date range column.
2. idx_applications_scheme_status (scheme_id, status)
   - Supports scheme-wise reports filtered by scheme and status.
   - Also supports searches by scheme_id alone.
Indexes consume storage and add write overhead. Add them to support known query patterns, not every column.
Reporting view
vw_application_report joins applications, students, institutes, schemes and disbursements. It provides one reusable reporting query.

This is a normal MySQL view, not a materialized view. It stores the query definition, not a separate copy of its result.
Important notes
- MySQL enforces CHECK constraints from version 8.0.16.
- The Day19 documents foreign key is expected to be named documents_ibfk_1. If yours differs, run SHOW CREATE TABLE documents; and replace the name in constraints.sql.
- The Day19 sample has only 20 applications. The optimizer might choose a table scan instead of an index. Use a larger test dataset to compare plans meaningfully.
- Do not claim an index improved performance unless the EXPLAIN output or measured runtime supports that conclusion.
- The SQL scripts are prepared for execution. Run them in your MySQL instance and capture actual screenshots before marking the task complete.