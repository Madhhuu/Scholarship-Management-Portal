# Day 14: Streams API

## Objective

Learn Java Streams and use them for sales analytics.

Topics covered:

- Stream creation
- Intermediate operations
- Terminal operations
- `filter()`
- `map()`
- `flatMap()`
- `sorted()`
- `distinct()`
- `limit()`
- `reduce()`
- `collect()`
- `count()`
- `anyMatch()`
- `Collectors.groupingBy()`
- `Collectors.partitioningBy()`
- `Collectors.toMap()`
- `Collectors.joining()`
- `Collectors.summarizingDouble()`
- Stream laziness
- Sequential vs parallel streams

## Task

Create a Sales Analytics application using a list of orders.

The program should:

1. Create sample sales orders.
2. Calculate revenue by category.
3. Find the top 3 customers.
4. Partition orders by status.
5. Calculate average basket size.
6. Create a comma-separated product list.
7. Demonstrate `filter`, `map`, `sorted`, `distinct`, `limit`, and `count`.
8. Demonstrate `reduce`.
9. Demonstrate `groupingBy`.
10. Demonstrate `partitioningBy`.
11. Demonstrate `toMap`.
12. Demonstrate `joining`.
13. Demonstrate `summarizingDouble`.
14. Compare sequential and parallel streams using a CPU-heavy operation.

## Important Stream Concept

A stream has two main stages.

```text
Source
  ↓
Intermediate Operations
  ↓
Terminal Operation
```

Example:

```java
orders.stream()
      .filter(Order::isCompleted)
      .mapToDouble(Order::getAmount)
      .sum();
```

`filter()` and `map()` are intermediate operations.

`sum()` is a terminal operation.

## Intermediate Operations

Common operations:

| Operation | Purpose |
|---|---|
| `filter()` | Select elements |
| `map()` | Transform elements |
| `flatMap()` | Flatten nested data |
| `sorted()` | Sort elements |
| `distinct()` | Remove duplicates |
| `limit()` | Take first N elements |

## Terminal Operations

Common operations:

| Operation | Purpose |
|---|---|
| `collect()` | Create a collection/result |
| `count()` | Count elements |
| `reduce()` | Combine elements |
| `anyMatch()` | Check whether any element matches |
| `forEach()` | Process each element |

## Collectors

### groupingBy

Groups data based on a property.

```java
Collectors.groupingBy(
    Order::getCategory,
    Collectors.summingDouble(Order::getAmount)
)
```

### partitioningBy

Creates two groups based on a boolean condition.

```java
Collectors.partitioningBy(Order::isCompleted)
```

### joining

Combines strings.

```java
Collectors.joining(", ")
```

### summarizingDouble

Provides:

- Count
- Sum
- Minimum
- Maximum
- Average

## Stream Laziness

Intermediate operations do not execute immediately.

They execute when a terminal operation is called.

Example:

```java
orders.stream()
      .filter(Order::isCompleted)
      .map(Order::getCustomer);
```

Nothing is processed until a terminal operation such as `collect()` or `forEach()` is called.

## Parallel Streams

Sequential stream:

```java
orders.stream()
```

Parallel stream:

```java
orders.parallelStream()
```

Parallel streams split work between multiple threads.

They are useful when:

- The dataset is large.
- Each operation is CPU-heavy.
- Operations are independent.

They can hurt performance when:

- The dataset is small.
- Operations are lightweight.
- Thread-management overhead is greater than the computation.
- The stream modifies shared data.

## Important Rule

Do not mutate external collections or variables inside streams.

Avoid:

```java
List<String> result = new ArrayList<>();

orders.stream()
      .forEach(order -> result.add(order.getCustomer()));
```

Prefer:

```java
List<String> result = orders.stream()
        .map(Order::getCustomer)
        .collect(Collectors.toList());
```

## Project Integration

Refactor project reports in the Scholarship Management Portal using Streams.

Examples:

- Applications grouped by status.
- Applications grouped by scheme.
- Number of applications per scheme.
- Verified and rejected application counts.
- Student application summaries.
- Report data transformed using `map()`.
- Duplicate records removed using `distinct()`.
- Results sorted using `sorted()`.
- Reports collected using `Collectors`.

Every report should use `Collectors` where a collection or grouped result is required.

## Git Task

Create:

```text
Daily Task/day-14-streams-api/
```

Files:

```text
README.md
SalesAnalytics.java
Output.md
```

Commit:

```bash
git add "Daily Task/day-14-streams-api/"
git commit -m "Complete Day 14 Streams API"
git push origin main
```

## Completion Checklist

- [ ] Stream creation
- [ ] `filter()`
- [ ] `map()`
- [ ] `flatMap()`
- [ ] `sorted()`
- [ ] `distinct()`
- [ ] `limit()`
- [ ] `reduce()`
- [ ] `collect()`
- [ ] `count()`
- [ ] `anyMatch()`
- [ ] `groupingBy()`
- [ ] `partitioningBy()`
- [ ] `toMap()`
- [ ] `joining()`
- [ ] `summarizingDouble()`
- [ ] Stream laziness
- [ ] Sequential vs parallel comparison
- [ ] No external mutation inside streams
- [ ] Project reports refactored using Streams