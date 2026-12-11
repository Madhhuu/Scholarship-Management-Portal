-- DAY 22: TRANSACTIONS
-- Project: Scholarship Management Portal
-- MySQL 8.0+ / InnoDB
--
-- Topics: COMMIT, ROLLBACK, ACID, autocommit, SAVEPOINT,
-- isolation levels, lost updates, SELECT ... FOR UPDATE.
--
-- Run this script section by section. Do not run the two-session
-- demonstration as one uninterrupted script.

-- ============================================================
-- PART 1: BANK TRANSFER LAB (independent test database)
-- ============================================================

CREATE DATABASE IF NOT EXISTS day22_transaction_lab;
USE day22_transaction_lab;

DROP TABLE IF EXISTS bank_accounts;

CREATE TABLE bank_accounts (
    account_id INT PRIMARY KEY,
    account_name VARCHAR(50) NOT NULL,
    balance DECIMAL(12,2) NOT NULL,
    CONSTRAINT chk_balance_nonnegative CHECK (balance >= 0)
) ENGINE = InnoDB;

INSERT INTO bank_accounts (account_id, account_name, balance)
VALUES
(1, 'Account A', 5000.00),
(2, 'Account B', 3000.00);

SELECT * FROM bank_accounts;

-- Successful transfer: Account A sends 1000 to Account B.
START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 1000
WHERE account_id = 1 AND balance >= 1000;

-- Confirm one row was updated before continuing.
SELECT ROW_COUNT() AS debit_rows;

UPDATE bank_accounts
SET balance = balance + 1000
WHERE account_id = 2;

SELECT * FROM bank_accounts;

-- If both updates are correct:
COMMIT;

-- Expected balances after COMMIT:
-- Account A = 4000.00
-- Account B = 4000.00


-- Forced failure: transfer 500, then deliberately cancel it.
START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 500
WHERE account_id = 1 AND balance >= 500;

UPDATE bank_accounts
SET balance = balance + 500
WHERE account_id = 2;

-- Check the temporary values before cancelling.
SELECT * FROM bank_accounts;

ROLLBACK;

-- Expected balances after ROLLBACK remain:
-- Account A = 4000.00
-- Account B = 4000.00
SELECT * FROM bank_accounts;


-- SAVEPOINT example.
START TRANSACTION;

SAVEPOINT before_bonus;

UPDATE bank_accounts
SET balance = balance + 100
WHERE account_id = 1;

SELECT * FROM bank_accounts;

ROLLBACK TO SAVEPOINT before_bonus;
COMMIT;

-- The bonus update was undone. Balances remain unchanged.
SELECT * FROM bank_accounts;
