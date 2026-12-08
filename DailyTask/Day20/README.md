
# Day 20: Joins and Aggregations

## Objective
To understand SQL joins and aggregate functions and generate business reports using the Scholarship Management Portal database.

## Topics Covered

1. INNER JOIN
2. LEFT JOIN
3. RIGHT JOIN
4. FULL OUTER JOIN using UNION
5. SELF JOIN
6. GROUP BY
7. HAVING
8. COUNT()
9. SUM()
10. AVG()
11. WHERE vs HAVING
12. COUNT(*) vs COUNT(column)

## Database

Database: scholarship_portal_day19

Tables used:
- students
- institutes
- schemes
- applications
- documents
- verifications
- disbursements

## Files

- joins.sql: Contains SQL join and aggregation practice queries.
- reports.sql: Contains five business reports for the Scholarship Management Portal.

## Business Reports

1. Student Application Report
2. Scheme-wise Application Report
3. Institute-wise Scholarship Report
4. Verification Summary
5. Scheme-wise Disbursement Report

## How to Execute

1. Open MySQL Workbench.
2. Open the Day 19 database.
3. Run schema.sql and seed.sql if the database is not already created and populated.
4. Open joins.sql.
5. Execute the queries.
6. Open reports.sql.
7. Execute the business reports.

## Expected Learning Outcome

- Understand different SQL JOIN operations.
- Combine information from multiple tables.
- Generate reports using GROUP BY and aggregate functions.
- Filter grouped data using HAVING.
- Identify missing related records using LEFT JOIN and IS NULL.
- Avoid unintended duplicate rows when joining tables.
