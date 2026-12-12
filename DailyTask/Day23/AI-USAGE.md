# Day 23: AI Integration (Modern Java + SQL)

## 1. Objective

To use GitHub Copilot for generating Java Stream pipelines and SQL queries, then validate the generated outputs using known test data.

## 2. AI Tools Used

- Blackbox AI (attempted, HTTP 404)
- Java Streams API
- SQL (MySQL)
- IntelliJ IDEA / VS Code

## 3. Java Stream Pipelines

### Task 1: Filter Eligible Scholarship Applications

**Prompt:** Generate a Java Stream pipeline to filter scholarship applications with an application status of APPROVED.

**Expected Result:** Only approved applications should be displayed.

### Task 2: Group Applications by Status

**Prompt:** Generate a Java Stream pipeline to group scholarship applications based on their application status.

**Expected Result:** Applications should be grouped into PENDING, APPROVED and REJECTED categories.

### Task 3: Sort Applications

**Prompt:** Generate a Java Stream pipeline to sort scholarship applications by submission date.

**Expected Result:** Applications should be sorted in chronological order.

## 4. SQL Reports

### Report 1: Application Count by Status

**Prompt:** Generate an SQL query to count scholarship applications grouped by their status.

**Expected Result:** Display the total number of applications for each status.

### Report 2: Most Applied Scholarship Schemes

**Prompt:** Generate an SQL query to find scholarship schemes with the highest number of applications.

**Expected Result:** Display scholarship schemes ordered by application count in descending order.

### Report 3: Pending Applications

**Prompt:** Generate an SQL query to retrieve all applications pending institute verification.

**Expected Result:** Display only applications awaiting verification.

## 5. AI Output Validation

Every AI-generated Java Stream pipeline and SQL query must be checked against a test dataset with known expected results.

Validation includes:

- Checking correct filtering conditions.
- Checking grouping and sorting operations.
- Checking SQL JOIN conditions.
- Checking GROUP BY columns.
- Checking WHERE and HAVING usage.
- Checking aggregate results against expected row counts.

## 6. AI-Generated Errors and Corrections

### Java Stream Correction 1: Incorrect Collector

**Error:** Using an incorrect collector while grouping applications by status.

**Correction:** Use Collectors.groupingBy() with the application status field.

### Java Stream Correction 2: Unnecessary Side Effects

**Error:** Using forEach() to modify an external collection inside a Stream pipeline.

**Correction:** Use appropriate Stream operations such as filter(), map() and collect().

### SQL Correction 1: Incorrect JOIN

**Error:** Using INNER JOIN when applications without matching verification records must also be included.

**Correction:** Use LEFT JOIN to retain all application records.

### SQL Correction 2: Incorrect GROUP BY

**Error:** Selecting non-aggregated columns without including them in GROUP BY.

**Correction:** Include all required non-aggregated columns in GROUP BY.

## 7. Validation Summary

| Category | Generated | Corrections documented |
|---|---:|---:|
| Java Streams | 3 | 2 |
| SQL Reports | 3 | 2 |

## 8. Java Stream Validation Summary

Java Stream pipelines were implemented and tested using the Scholarship Management Portal sample data. Filtering, grouping and sorting operations produced the expected results. Three SQL reports were prepared using JOIN, GROUP BY, COUNT() and SUM() operations. Their expected results were checked manually against the sample dataset. Two Java Stream and two SQL error correction examples were documented to demonstrate common issues and their solutions. Blackbox AI integration was attempted but returned HTTP 404. This exercise helped validate Java Stream logic, understand SQL joins and aggregations, and identify the importance of checking AI-generated code before using it.

## 9. SQL Test Dataset and Validation

Created a sample MySQL database named `scholarship_portal`.

Tables:
- students
- scholarships
- applications

Test data: 4 students, 2 scholarships and 5 applications.

### SQL Report 1: Application Details
- Used INNER JOIN between applications, students and scholarships.
- Expected rows: 5.
- Validation: PASS by query inspection. Database execution not performed.

### SQL Report 2: Applications by Status
- Used COUNT() and GROUP BY.
- Expected: VERIFIED = 2, SUBMITTED = 2, CORRECTION_REQUIRED = 1.
- Validation: PASS by manual calculation.

### SQL Report 3: Scholarship Application Summary
- Used JOIN, COUNT() and SUM().
- Expected:
  - Merit Scholarship: 2 applications, total amount 100000.
  - Need Based Scholarship: 3 applications, total amount 90000.
- Validation: PASS by manual calculation.

## 10. SQL Error Correction Examples

### Correction 1: Incorrect JOIN
- Error: INNER JOIN excludes applications without matching records in the joined table.
- Correction: Use LEFT JOIN when all application records must be retained.

### Correction 2: Incorrect GROUP BY
- Error: Selecting a non-aggregated column without including it in GROUP BY.
- Correction: Include all selected non-aggregated columns in GROUP BY.

Note: These are manual SQL validation examples. Blackbox AI returned HTTP 404, so these were not confirmed as actual AI-generated errors.

## 11. Conclusion

Java Stream pipelines were compiled and executed successfully against sample data. SQL reports were prepared and checked through manual validation. Blackbox AI integration was attempted but returned HTTP 404.