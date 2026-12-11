Day 22: Transactions
Project
Scholarship Management Portal
Objective
Understand transaction management and protect concurrent updates in a database.
Files
- transactions.sql: bank transfer lab, COMMIT, ROLLBACK, SAVEPOINT, lost update demonstration, row locking, and the project's scholarship disbursement transaction.
- README.md: concepts and execution instructions.
- Output.md: expected observations and screenshot checklist.
1. Bank Transfer Lab
The independent test database day22_transaction_lab contains bank_accounts.

Initial balances:
- Account A: 5000
- Account B: 3000
Successful transfer:
- Transfer 1000 from A to B.
- COMMIT saves both updates.
- Expected balances: A = 4000, B = 4000.
Forced failure:
- Start another transfer of 500.
- ROLLBACK cancels both updates.
- Expected balances remain A = 4000, B = 4000.
2. ACID properties
- Atomicity: all operations in a transaction succeed together or are rolled back.
- Consistency: constraints and business rules remain valid.
- Isolation: concurrent transactions do not produce unsafe interference.
- Durability: committed changes persist.
3. Autocommit and transaction commands
- @@autocommit shows whether MySQL automatically commits standalone statements.
- START TRANSACTION begins a transaction.
- COMMIT saves the transaction.
- ROLLBACK cancels uncommitted changes.
- SAVEPOINT marks a point inside a transaction.
- ROLLBACK TO SAVEPOINT undoes changes made after that point.
4. Two-session lost update lab
Open two query tabs in MySQL Workbench. Each tab is a separate database session.

First, reset account 1 to 4000.

Session A:
USE day22_transaction_lab;
START TRANSACTION;
SELECT balance FROM bank_accounts WHERE account_id = 1;
Session B:
USE day22_transaction_lab;
START TRANSACTION;
SELECT balance FROM bank_accounts WHERE account_id = 1;
Both sessions read 4000.

Session A:
UPDATE bank_accounts SET balance = 3900 WHERE account_id = 1;
COMMIT;
Session B uses its stale calculation:
UPDATE bank_accounts SET balance = 3800 WHERE account_id = 1;
COMMIT;
The final value is 3800. Session A's change was overwritten. This demonstrates a lost update.
5. Prevent the lost update
Reset account 1 to 4000. Run the following in Session A:
START TRANSACTION;
SELECT balance
FROM bank_accounts
WHERE account_id = 1
FOR UPDATE;
In Session B, run the same locking SELECT. Session B waits.

Session A:
UPDATE bank_accounts
SET balance = balance - 100
WHERE account_id = 1;
COMMIT;
Session B's SELECT now completes and sees the latest committed balance. Then run:
UPDATE bank_accounts
SET balance = balance - 200
WHERE account_id = 1;
COMMIT;
Expected final balance: 3700. Both changes are preserved.
6. Project's critical operation
The selected operation is processing a scholarship disbursement. The concurrency-sensitive requirement is to prevent the same approved application from being disbursed twice.

The project SQL section uses SELECT ... FOR UPDATE on the parent application row, checks approval status, checks for an existing disbursement, and inserts within a transaction.
Schema assumptions to verify
The project section assumes:
- Database: scholarship_portal_day19
- applications(application_id, status, requested_amount)
- disbursements(disbursement_id, application_id, amount, payment_status)
- Approved status value: Approved
Check your actual project schema before uncommenting and running this section. Use test records only. If the project supports multiple instalments per application, do not add a unique constraint on disbursements.application_id without confirming the business rule.
7. Isolation levels
MySQL InnoDB commonly defaults to REPEATABLE READ.
- READ UNCOMMITTED: dirty reads are possible.
- READ COMMITTED: prevents dirty reads.
- REPEATABLE READ: prevents dirty and non-repeatable reads; InnoDB uses MVCC and locking mechanisms for consistent behaviour.
- SERIALIZABLE: strongest isolation, with reduced concurrency.
Anomalies:
- Dirty read: reading another transaction's uncommitted value.
- Non-repeatable read: reading the same row twice and seeing a different committed value.
- Phantom read: repeating a range query and seeing a changed set of rows.
- Lost update: one concurrent update overwrites another.
Execution notes
1. Run the bank transfer section first.
2. Run the two-session demonstrations manually in separate Workbench tabs.
3. Run the project transaction only after verifying table and column names.
4. Capture your own screenshots. Output.md lists the required screenshots.
All tables used by transaction examples must use InnoDB. Run on a local test database, not production data.