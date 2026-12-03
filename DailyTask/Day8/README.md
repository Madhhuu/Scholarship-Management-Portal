# Day 8: Collections Framework - Part 2

## Objective

Learn Java Map collections and understand how sorting works with Comparable and Comparator.

## Topics Covered

- Map
- HashMap
- LinkedHashMap
- TreeMap
- Comparable
- Comparator
- `Comparator.comparing()`
- `reversed()`
- `thenComparing()`
- `equals()` and `hashCode()`
- HashMap lookup
- Frequency counting with `merge()`

## HashMap vs LinkedHashMap vs TreeMap

| Map | Ordering | Main Use |
|---|---|---|
| HashMap | No guaranteed order | Fast lookup |
| LinkedHashMap | Insertion order | Lookup with predictable order |
| TreeMap | Sorted by key | Sorted reports |

## Comparable

Comparable defines the natural ordering of a class.

Example:

```java
class Employee implements Comparable<Employee> {
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }
}
```

Here, employees are naturally sorted by ID.

## Comparator

Comparator defines custom sorting rules.

Example:

```java
Comparator<Employee> bySalary =
        Comparator.comparing(Employee::getSalary).reversed();
```

Multiple conditions can be combined:

```java
Comparator<Employee> bySalary =
        Comparator.comparing(Employee::getSalary)
                  .reversed()
                  .thenComparing(Employee::getName);
```

This sorts salary in descending order and uses name as the second condition.

## equals() and hashCode()

If two objects are equal according to `equals()`, they must return the same `hashCode()`.

This is important when objects are stored in HashMap or HashSet.

Incorrect implementation:

```java
@Override
public boolean equals(Object obj) {
    return this.id == ((Employee) obj).id;
}
```

without a matching `hashCode()` can cause incorrect collection behavior.

## Practical Task: Employee Directory

Implement:

1. HashMap for employee lookup.
2. `merge()` for frequency counting.
3. TreeMap for a department report.
4. Comparable for sorting employees by ID.
5. Comparator for salary sorting.
6. A second Comparator for department/name sorting.
7. A missing `hashCode()` demonstration and fix.

## Project Application

Apply Maps to the console application.

Examples:

- Employee ID → Employee
- Department → Employee count
- Status → Number of applications

Implement FR4-FR6.

## Acceptance Criteria

- HashMap is used for lookup.
- TreeMap produces a sorted report.
- Comparable is demonstrated.
- At least two Comparators are demonstrated.
- `merge()` is used for frequency counting.
- `equals()` and `hashCode()` follow the contract.