# Day 8 Output

## Program Output

```text
Employee Lookup:
103 - Cathy - IT - ₹75000.0

Department Frequency:
{HR=1, Finance=1, IT=3}

Sorted Department Report:
Finance : 1
HR : 1
IT : 3

Employees by ID:
101 - Arun - IT - ₹60000.0
102 - Bala - HR - ₹50000.0
103 - Cathy - IT - ₹75000.0
104 - Divya - Finance - ₹70000.0
105 - Esha - IT - ₹75000.0

Employees by Salary:
103 - Cathy - IT - ₹75000.0
105 - Esha - IT - ₹75000.0
104 - Divya - Finance - ₹70000.0
101 - Arun - IT - ₹60000.0
102 - Bala - HR - ₹50000.0

Employees by Department:
104 - Divya - Finance - ₹70000.0
102 - Bala - HR - ₹50000.0
101 - Arun - IT - ₹60000.0
103 - Cathy - IT - ₹75000.0
105 - Esha - IT - ₹75000.0

Top 5 Salary Employees:
103 - Cathy - IT - ₹75000.0
105 - Esha - IT - ₹75000.0
104 - Divya - Finance - ₹70000.0
101 - Arun - IT - ₹60000.0
102 - Bala - HR - ₹50000.0

Equals and HashCode:
e1 equals e2: true
Same hashCode: true
```

## Concepts Demonstrated

- HashMap for employee lookup.
- `merge()` for department frequency counting.
- TreeMap for sorted department reports.
- Comparable for natural ordering by employee ID.
- Comparator for salary sorting.
- `reversed()` for descending salary order.
- `thenComparing()` for secondary sorting.
- Top-5 salary selection.
- `equals()` and `hashCode()` contract.

## Collection Choice

| Requirement | Collection |
|---|---|
| Employee lookup | HashMap |
| Frequency count | HashMap |
| Sorted department report | TreeMap |
| Employee sorting | ArrayList + Comparable |
| Custom salary sorting | Comparator |

## Acceptance Check

- Map lookup implemented.
- Sorted report implemented.
- Two Comparators implemented.
- `merge()` demonstrated.
- Comparable demonstrated.
- `equals()` and `hashCode()` implemented consistently.