-- Separate test database. InnoDB supports transactions.
CREATE DATABASE IF NOT EXISTS assignment5_transaction_test;
USE assignment5_transaction_test;
DROP TABLE IF EXISTS transaction_demo;
CREATE TABLE transaction_demo (
 account_id INT PRIMARY KEY,
 account_name VARCHAR(50) NOT NULL,
 balance DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;
INSERT INTO transaction_demo VALUES (1,'Account A',2000.00),(2,'Account B',1000.00);

-- COMMIT: transfer 500 from A to B.
START TRANSACTION;
UPDATE transaction_demo SET balance=balance-500 WHERE account_id=1;
UPDATE transaction_demo SET balance=balance+500 WHERE account_id=2;
COMMIT;
SELECT * FROM transaction_demo ORDER BY account_id;
-- Expected committed balances: A=1500, B=1500.

-- ROLLBACK: attempt another deduction, then cancel it.
START TRANSACTION;
UPDATE transaction_demo SET balance=balance-300 WHERE account_id=1;
SELECT * FROM transaction_demo WHERE account_id=1; -- 1200 inside transaction
ROLLBACK;
SELECT * FROM transaction_demo ORDER BY account_id;
-- Expected after rollback: A=1500, B=1500.
