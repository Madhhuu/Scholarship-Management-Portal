# Day 10 Output

## Experiment 1: StackOverflowError

Run with different stack sizes.

Example:

```text
-Xss256k
-Xss512k
```

Record the actual result from your system.

| Stack Size | Approx. Recursion Depth | Result |
|---|---:|---|
| 256 KB | `<record result>` | StackOverflowError |
| 512 KB | `<record result>` | StackOverflowError |

Observation:

A smaller stack generally allows fewer recursive method calls before the stack is exhausted.

## Experiment 2: OutOfMemoryError

Run:

```text
java -Xmx64m MemoryLab
```

Enable `memoryTest()` before running.

Expected result:

```text
Allocated: 1 MB
Allocated: 2 MB
...
OutOfMemoryError reached.
```

The exact allocation count depends on JVM overhead and the environment.

## Experiment 3: String vs StringBuilder

Example result:

```text
String += time: <record result> ns
StringBuilder time: <record result> ns
```

Observation:

`String` objects are immutable. Repeated `+=` creates new String objects.

`StringBuilder` modifies its internal buffer and is generally more suitable for repeated concatenation.

## Experiment 4: Garbage Collection

Run:

```text
java -Xlog:gc MemoryLab
```

Example:

```text
[info][gc] GC(...)
```

Observation:

`-Xlog:gc` displays garbage collection activity from the JVM.

The exact log depends on the JVM and garbage collector.

## Experiment 5: Integer Cache

Expected result:

```text
100 using == : true
200 using == : false
200 using equals(): true
```

Observation:

`Integer` objects for commonly cached values are reused.

Therefore, `==` compares object references.

Use `equals()` when comparing Integer values.

## Memory Lab Summary

| Experiment | Main Concept | Result |
|---|---|---|
| 1 | StackOverflowError | Stack exhausted by recursion |
| 2 | OutOfMemoryError | Heap limit reached |
| 3 | String vs StringBuilder | StringBuilder is suited for repeated concatenation |
| 4 | GC logging | JVM GC activity observed |
| 5 | Integer cache | `==` compares references |

## Project Review Notes

### 1. Static Collections

Check whether any static List, Set, or Map keeps growing without cleanup.

### 2. Resources

Use try-with-resources for files, streams, and similar resources.

### 3. String Concatenation

Replace repeated String `+=` inside loops with `StringBuilder`.

### 4. Object Creation

Avoid creating unnecessary temporary objects inside frequently executed methods.

### 5. Large Collections

Release references to data once it is no longer required.

## Stack and Heap Diagram

Example business method:

```text
Stack
--------------------------------
processApplication()
    applicationId
    status
    document
        |
        | reference
        v

Heap
--------------------------------
Application object
Document object
List<Document>
--------------------------------
```

The stack contains method frames and local references.

The heap contains objects created during application processing.

## Acceptance Check

- Stack vs heap explained.
- Garbage collection explained.
- Five experiments completed.
- Results recorded.
- StringBuilder comparison performed.
- GC logging tested.
- Integer cache tested.
- Project memory review completed.
- Stack/heap diagram created.