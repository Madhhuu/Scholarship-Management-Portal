# Day 15: Optional & Date/Time

## Objective

Learn how to handle missing values safely with `Optional` and work with dates and times using `java.time`.

Topics covered:

- `Optional.of()`
- `Optional.ofNullable()`
- `Optional.empty()`
- `map()`
- `flatMap()`
- `orElse()`
- `orElseGet()`
- `orElseThrow()`
- Custom exceptions
- `LocalDate`
- `LocalDateTime`
- `ZonedDateTime`
- `Duration`
- `Period`
- `DateTimeFormatter`
- IST and UTC conversion
- Avoiding `null`
- Why `Optional` should not be used everywhere

## Task

Build a Subscription Calculator.

The program should:

1. Find a subscription using `Optional`.
2. Avoid returning `null`.
3. Calculate subscription expiry date.
4. Calculate days remaining.
5. Calculate a grace period.
6. Convert IST time to UTC.
7. Convert UTC time to IST.
8. Format dates using `DateTimeFormatter`.
9. Demonstrate `Optional.map()`.
10. Demonstrate `Optional.flatMap()`.
11. Demonstrate `orElse()`.
12. Demonstrate `orElseGet()`.
13. Demonstrate `orElseThrow()`.
14. Use a custom exception for missing subscriptions.
15. Demonstrate `Duration` and `Period`.

## Optional

`Optional<T>` represents a value that might or might not exist.

Instead of:

```java
Subscription findById(int id)
```

where the method might return `null`, use:

```java
Optional<Subscription> findById(int id)
```

### Optional.of()

Use when the value is known to be non-null.

```java
Optional<String> name = Optional.of("Hema");
```

Passing `null` to `Optional.of()` causes `NullPointerException`.

### Optional.ofNullable()

Use when the value might be null.

```java
Optional<String> name =
        Optional.ofNullable(possibleName);
```

### Optional.empty()

Represents no value.

```java
Optional<String> name = Optional.empty();
```

## Reading Optional Values

### orElse()

Returns the value or a default value.

```java
String name = optionalName.orElse("Unknown");
```

### orElseGet()

Creates the default value only when needed.

```java
String name = optionalName.orElseGet(
        () -> "Unknown"
);
```

### orElseThrow()

Throws an exception when the value is absent.

```java
Subscription subscription =
        optionalSubscription.orElseThrow(
                () -> new SubscriptionNotFoundException(
                        "Subscription not found"
                )
        );
```

## map()

Use `map()` to transform the value inside an Optional.

```java
Optional<String> name =
        optionalSubscription.map(Subscription::getPlan);
```

## flatMap()

Use `flatMap()` when the transformation itself returns an Optional.

```java
Optional<String> email =
        optionalSubscription.flatMap(
                Subscription::getEmail
        );
```

## When NOT to Use Optional

Do not normally use `Optional` for:

- Class fields