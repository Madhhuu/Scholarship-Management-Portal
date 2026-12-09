Day 21: Output and Validation
1. Constraints added
- CHECK annual_amount > 0 in schemes.
- CHECK requested_amount > 0 in applications.
- CHECK amount > 0 in disbursements.
- UNIQUE (application_id, document_type) in documents.
- DEFAULT application status = Submitted.
- DEFAULT verification result = Pending.
- DEFAULT payment status = Pending.
- ON DELETE CASCADE and ON UPDATE CASCADE from applications to documents.
Existing Day19 primary keys, foreign keys, NOT NULL, UNIQUE email, status CHECK constraints and TRUE defaults are retained.
2. Expected constraint test results
Test	Expected result
Insert NULL student name	Rejected by NOT NULL
Insert duplicate email	Rejected by UNIQUE
Insert duplicate student ID	Rejected by PRIMARY KEY
Insert application with unknown student ID	Rejected by FOREIGN KEY
Insert negative scheme amount	Rejected by CHECK
Insert negative requested amount	Rejected by CHECK
Insert invalid application status	Rejected by CHECK
Insert zero disbursement amount	Rejected by CHECK
Insert duplicate document type for same application	Rejected by composite UNIQUE
Omit application status	Insert succeeds with Submitted
Delete test application	Related test document is deleted


These are expected outcomes based on the SQL definitions. They are not claimed as executed results. Run each test in MySQL to record the actual output.
3. Indexes created
Index	Columns	Reason
idx_applications_status_date	(status, application_date)	Status and date-range reporting
idx_applications_scheme_status	(scheme_id, status)	Scheme-wise status reporting


4. EXPLAIN comparison
Capture two screenshots for the same SELECT:
1. Baseline EXPLAIN before idx_applications_status_date.
2. EXPLAIN after creating idx_applications_status_date.
Compare type, possible_keys, key, rows and Extra.

The small Day19 dataset might cause MySQL to use a table scan in both cases. If this happens, explain that the table is too small for the optimizer to prefer the index. Repeat with more test rows for a meaningful comparison.
5. Reporting view
Created vw_application_report.

It displays:
- Student name
- Institute name
- Scheme name
- Application date and status
- Requested amount
- Disbursed amount and payment status
6. Screenshot checklist
- [ ] Constraints and indexes created successfully
- [ ] NOT NULL / UNIQUE / PRIMARY KEY failure
- [ ] FOREIGN KEY failure
- [ ] CHECK constraint failure
- [ ] Composite UNIQUE failure
- [ ] DEFAULT status output
- [ ] Cascade count before delete = 1
- [ ] Cascade count after delete = 0
- [ ] EXPLAIN before index
- [ ] EXPLAIN after index
- [ ] Reporting view output
7. Completion
SQL files are prepared against the Day19 schema. Execute them in MySQL Workbench, verify the results, and add the actual screenshots before marking the task fully complete.