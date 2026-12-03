# Day 10: Memory Management

## Objective

Understand Java memory management, stack and heap usage, garbage collection, and common memory-related problems.

## Topics Covered

- Stack memory
- Heap memory
- Stack frames
- Heap objects
- Object reachability
- Garbage Collection
- Young generation
- Old generation
- Minor GC
- Major GC
- `StackOverflowError`
- `OutOfMemoryError`
- String concatenation
- `StringBuilder`
- Integer cache
- JVM memory options

## Stack vs Heap

### Stack

The stack stores method call information and local variables.

Each method call creates a stack frame.

Example:

```java
void calculate() {
    int value = 10;
}
```

The local variable `value` belongs to the method's stack frame.

### Heap

The heap stores objects created using `new`.

Example:

```java
Employee employee = new Employee();
```

The reference is stored in the stack frame, while the `Employee` object is stored in the heap.

## Garbage Collection

Garbage Collection removes objects that are no longer reachable.

Example:

```java
Employee e = new Employee();
e = null;
```

The original object is no longer reachable through `e`.

The JVM can later reclaim its memory.

## Generations

Java heap memory is commonly organized into:

- Young Generation
- Old Generation

New objects usually start in the young generation.

Objects that survive garbage collection can move to the old generation.

## Minor and Major GC

### Minor GC

Handles garbage collection in the young generation.

### Major GC

Handles collection involving the old generation.

The exact behavior depends on the garbage collector being used.

## Memory Pitfalls

### 1. Growing Static Collections

A static collection remains reachable while its class remains loaded.

```java
static List<String> data = new ArrayList<>();
```

Continuously adding data can cause memory growth.

### 2. Unclosed Resources

Files, streams, and other resources should be closed properly.

Use try-with-resources.

### 3. String Concatenation in Loops

Repeated:

```java
result += value;
```

creates many intermediate String objects.

`StringBuilder` is more suitable for repeated concatenation.

### 4. Integer Cache

Small Integer values are cached by Java.

Therefore:

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b);
```

prints:

```text
true
```

But:

```java
Integer a = 200;
Integer b = 200;

System.out.println(a == b);
```

should not be used to compare Integer values.

Use:

```java
a.equals(b)
```

instead.

## Memory Lab

Perform five experiments.

### Experiment 1: StackOverflowError

Run the recursive program with different stack sizes.

Example:

```text
-Xss256k
-Xss512k
```

Record the approximate recursion depth before `StackOverflowError`.

### Experiment 2: OutOfMemoryError

Run with:

```text
-Xmx64m
```

Continuously allocate memory until `OutOfMemoryError` occurs.

### Experiment 3: String Performance

Compare:

```text
String +=
StringBuilder
```

inside a loop.

Record execution time.

### Experiment 4: GC Logging

Run the program with:

```text
-Xlog:gc
```

Observe garbage collection messages.

### Experiment 5: Integer Cache

Compare Integer objects using:

```text
==
```

and:

```text
equals()
```

Record the result.

## Project Review

Review the Scholarship Management Portal for:

- Growing static collections
- Unclosed resources
- Repeated String concatenation
- Unnecessary object creation
- Large collections retained longer than required

Also draw a stack/heap diagram for one business method.

Example:

```text
main()
  |
  v
processApplication()
  |
  +-- local variables → Stack
  |
  +-- Application object → Heap
  |
  +-- Document list → Heap
```

## Acceptance Criteria

- All five experiments are completed.
- Results are recorded in a table.
- Each experiment is explained in your own words.
- Stack and heap are clearly distinguished.
- Project memory pitfalls are reviewed.
- A stack/heap diagram is included.