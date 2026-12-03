# Day 9: Generics

## Objective

Learn Java Generics and use them to build reusable, type-safe classes and methods.

## Topics Covered

- Generic classes
- Generic methods
- Bounded types
- Wildcards
- `? extends`
- `? super`
- PECS
- Type erasure
- `Comparable`
- Try-with-resources
- `AutoCloseable`
- Generic repositories
- CSV data loading

## Generic Class

A generic class works with different data types without writing separate classes.

Example:

```java
class Pair<K, V> {
    K key;
    V value;
}
```

The same class can store different types:

```text
Pair<Integer, String>
Pair<String, Double>
```

## Bounded Types

A bounded type restricts the allowed types.

```java
class Box<T extends Number>
```

Here, `T` must be a subclass of `Number`.

## Generic Method

A generic method can work with different types.

```java
<T extends Comparable<T>> T max(T a, T b)
```

The type must implement `Comparable`.

## Wildcards

### ? extends

Used when reading values from a generic collection.

```java
List<? extends Number>
```

### ? super

Used when adding values to a generic collection.

```java
List<? super Integer>
```

Remember PECS:

```text
Producer Extends
Consumer Super
```

## Type Erasure

Java removes most generic type information during compilation.

Generics mainly provide compile-time type safety.

## Try-with-resources

Try-with-resources automatically closes resources implementing `AutoCloseable`.

```java
try (Scanner scanner = new Scanner(file)) {
    // use resource
}
```

No separate `close()` call is required.

## Practical Task: Generic Toolkit

Implement:

1. `Pair<K,V>`
2. `Box<T extends Number>`
3. Generic `max()` method
4. `? extends` method
5. `? super` method
6. CSV reading using try-with-resources
7. Custom `AutoCloseable`
8. Resource close-order demonstration

## Project Application

Create a reusable repository structure:

```text
CrudRepository<T, ID>
        |
        v
InMemoryRepository<T, ID>
```

The repository should support:

- Save
- Find by ID
- Find all
- Delete

Reuse the repository for different project entities.

Example:

```text
InMemoryRepository<Student, Integer>
InMemoryRepository<Application, Integer>
InMemoryRepository<Scheme, Integer>
```

Load initial seed data from a CSV file.

## Acceptance Criteria

- No raw types.
- No unchecked warnings.
- Generic classes and methods are used.
- Bounded types are demonstrated.
- `extends` and `super` wildcards are demonstrated.
- Try-with-resources is used.
- Resources close correctly.
- Repository is reusable for multiple entities.