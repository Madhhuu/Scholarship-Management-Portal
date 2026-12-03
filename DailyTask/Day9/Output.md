# Day 9 Output

## Program Output

```text
Pair: (101, Java)
Box value: 100.0
Max: 50
Sum: 60.0
Consumer list: [10, 20, 30]

CSV Products:
101 - Laptop - ₹55000.0
102 - Mouse - ₹800.0
103 - Keyboard - ₹1500.0

Resource Close Order:
Opened: First
Opened: Second
Using resources...
Closed: Second
Closed: First
```

## Concepts Demonstrated

- `Pair<K,V>` demonstrates a generic class.
- `Box<T extends Number>` demonstrates a bounded type.
- `max()` demonstrates a bounded generic method.
- `? extends Number` demonstrates the Producer side of PECS.
- `? super Integer` demonstrates the Consumer side of PECS.
- CSV data is read using try-with-resources.
- `Resource` implements `AutoCloseable`.
- Multiple resources close in reverse order.

## PECS

```text
Producer → extends
Consumer → super
```

## Repository Design

The project repository should use:

```text
CrudRepository<T, ID>
        ↓
InMemoryRepository<T, ID>
```

Example:

```text
InMemoryRepository<Student, Integer>
InMemoryRepository<Application, Integer>
InMemoryRepository<Scheme, Integer>
```

This allows the same repository implementation to work with different entity types.

## Acceptance Check

- No raw types.
- No unchecked operations.
- Generic class implemented.
- Generic method implemented.
- Bounded type implemented.
- `? extends` implemented.
- `? super` implemented.
- Try-with-resources implemented.
- AutoCloseable implemented.
- Close order verified.