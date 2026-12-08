
# Day 20: Joins and Aggregations - Output

## Database
scholarship_portal_day19

## Execution Summary

### joins.sql

| Query | Description | Expected Result |
|---|---|---|
| 1 | INNER JOIN students and applications | Matching student application records |
| 2 | LEFT JOIN institutes and applications | All institutes with matching applications |
| 3 | RIGHT JOIN schemes and applications | All application records with scheme details |
| 4 | FULL OUTER JOIN using UNION | All matching and unmatched records |
| 5 | SELF JOIN employees | Employee and manager names |
| 6 | GROUP BY with COUNT | Application count per scheme |
| 7 | SUM | Total requested amount per scheme |
| 8 | AVG with HAVING | Schemes with average requested amount above 20000 |
| 9 | LEFT JOIN with IS NULL | Students without applications |
| 10 | COUNT(*) and COUNT(column) | Total verification rows and non-NULL verification dates |

### reports.sql

| Report | Description |
|---|---|
| Report 1 | Student application details |
| Report 2 | Scheme-wise application count |
| Report 3 | Institute-wise requested amount |
| Report 4 | Verification result summary |
| Report 5 | Scheme-wise paid disbursement amount |

## Important Observations

1. INNER JOIN returns only matching records.
2. LEFT JOIN preserves all records from the left table.
3. RIGHT JOIN preserves all records from the right table.
4. MySQL uses LEFT JOIN, RIGHT JOIN and UNION to achieve a FULL OUTER JOIN result.
5. SELF JOIN connects records within the same table.
6. GROUP BY creates groups based on common values.
7. HAVING filters grouped results.
8. COUNT(*) counts all rows.
9. COUNT(column) ignores NULL values.
10. Aggregate functions help generate business reports.

## Validation

- The Day 19 database contains 20 students, 20 institutes and 20 schemes.
- It contains 20 applications, 20 documents, 20 verifications and 20 disbursements.
- Each application currently has one student, one institute and one scheme.
- Each application currently has one verification and one disbursement record.
- The students-without-applications query returns zero rows with the supplied seed data.
- The employee SELF JOIN uses a temporary practice table.

Note: These are expected checks based on the supplied Day 19 seed data. Record actual MySQL execution results after running the scripts.
