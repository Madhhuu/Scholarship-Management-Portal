# Day 13: Functional Programming

## Objective

Learn and apply Java functional programming using:

- Lambda expressions
- Functional interfaces
- Predicate
- Function
- Consumer
- Supplier
- Method references
- Predicate composition
- Function composition
- Custom functional interfaces
- Effectively-final variable capture

## Task

Build a Product Filter Engine using functional programming.

The program should:

1. Store a list of products.
2. Filter products using composed Predicates.
3. Filter based on:
   - Price
   - Category
   - Stock availability
4. Transform product data using Function chains.
5. Print products using Consumer.
6. Create default products using Supplier.
7. Use method references wherever a lambda can be replaced.
8. Create one custom `@FunctionalInterface`.

## Functional Interfaces

### Predicate<T>

Used when the result is `true` or `false`.

```java
Predicate<Product> inStock = Product::isInStock;
```

Useful methods:

- `and()`
- `or()`
- `negate()`

Example:

```java
Predicate<Product> filter =
        p -> p.getPrice() > 1000
        && p.getCategory().equals("Electronics");
```

### Function<T, R>

Used to transform one value into another.

```java
Function<Product, String> getName = Product::getName;
```

Useful methods:

- `andThen()`
- `compose()`

### Consumer<T>

Used to perform an action.

```java
Consumer<Product> printer = System.out::println;
```

### Supplier<T>

Used to create or supply a value.

```java
Supplier<Product> defaultProduct =
        () -> new Product(99, "Default Product", "General", 500, true);
```

## Method References

Java has four common types:

1. Static method

```java
Integer::parseInt
```

2. Instance method of a particular object

```java
System.out::println
```

3. Instance method of an arbitrary object of a type

```java
String::toUpperCase
```

4. Constructor reference

```java
Product::new
```

## Effectively-Final Capture

A lambda can access a local variable only when it is final or effectively final.

```java
String category = "Electronics";

Predicate<Product> filter =
        p -> p.getCategory().equals(category);
```

The value of `category` must not be changed after it is assigned.

## Project Integration

Apply functional programming to the Scholarship Management Portal.

Possible improvements:

- Replace simple anonymous classes with lambdas.
- Use `Predicate` for eligibility checks.
- Use `Function` for transforming application data.
- Use `Consumer` for processing or printing applications.
- Use `Supplier` for default objects.
- Express suitable Strategy implementations using lambdas.

## Git Task

Create the folder:

```text
Daily Task/day-13-functional-programming/
```

Add:

```text
README.md
FilterEngine.java
Output.md
```

Commit:

```bash
git add Daily Task/day-13-functional-programming/
git commit -m "Complete Day 13 Functional Programming"
git push origin main
```

## Completion Checklist

- [ ] Lambda expressions implemented
- [ ] Predicate implemented
- [ ] Predicate `and`, `or`, `negate` demonstrated
- [ ] Function implemented
- [ ] Function `andThen` demonstrated
- [ ] Consumer implemented
- [ ] Supplier implemented
- [ ] Four method reference types demonstrated
- [ ] Custom `@FunctionalInterface` created
- [ ] Effectively-final capture demonstrated
- [ ] Lambda replaced with method reference where suitable
- [ ] No anonymous inner class remains where a lambda fits
- [ ] Output documented