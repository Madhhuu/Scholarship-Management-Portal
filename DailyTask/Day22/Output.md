Day 22: Expected Output
Bank transfer lab
Stage	Account A	Account B
Initial balances	5000.00	3000.00
After transfer of 1000 and COMMIT	4000.00	4000.00
After attempted transfer of 500 and ROLLBACK	4000.00	4000.00
After SAVEPOINT rollback	4000.00	4000.00


Lost update demonstration
Both sessions read 4000. Session A writes 3900 and commits. Session B then writes its stale calculated value of 3800 and commits. Final balance: 3800. Session A's update is lost.
Lost update prevention
After resetting the balance to 4000, Session A locks the row using SELECT ... FOR UPDATE. Session B waits. A subtracts 100 and commits. B then reads the current value, subtracts 200 and commits. Final balance: 3700.
Project transaction
The project transaction should insert one disbursement for an approved application. A second session attempting the same application waits for the row lock and then its guarded insert should affect zero rows.

The rollback test should leave no temporary disbursement row.
Screenshots to capture
1. Initial bank account balances.
2. Successful bank transfer after COMMIT.
3. Temporary balances before ROLLBACK.
4. Balances after ROLLBACK.
5. SAVEPOINT and rollback result.
6. Session A and Session B showing the lost update.
7. Session B waiting on SELECT ... FOR UPDATE.
8. Final balance after both locked updates.
9. Project disbursement committed successfully.
10. Project rollback showing the temporary row is absent.
11. @@autocommit and @@transaction_isolation results.
These are expected results, not actual MySQL execution screenshots. Run the script and capture your own output before submission.