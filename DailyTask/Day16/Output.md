# Day 16: Concurrency Essentials Output

## Program

`PriceAggregator.java`

## Sample Output

The thread names and exact timings vary between systems.

```text
=== Sequential ===
main fetching from Supplier A
main fetching from Supplier B
main fetching from Supplier C
Supplier C failed: Supplier C is unavailable
Total Price: ₹2200.0
Sequential Time: 4500 ms

=== ExecutorService + Callable ===
pool-1-thread-1 fetching from Supplier A
pool-1-thread-2 fetching from Supplier B
pool-1-thread-3 fetching from Supplier C
Supplier C failed: Supplier C is unavailable
Total Price: ₹2200.0
ExecutorService Time: 1500 ms

=== CompletableFuture ===
ForkJoinPool.commonPool-worker-1 fetching from Supplier A
ForkJoinPool.commonPool-worker-2 fetching from Supplier B
ForkJoinPool.commonPool-worker-3 fetching from Supplier C
Supplier C failed: Supplier C is unavailable
Total Price: ₹3300.0
CompletableFuture Time: 1500 ms

All supplier operations completed.
```

Note: The CompletableFuture total includes the `thenApply()` operation, which increases Supplier A's price by 10%.

## Timing Comparison

| Approach | Approximate Time | Execution |
|---|---:|---|
| Sequential | 4500 ms | One supplier after another |
| ExecutorService | 1500 ms | Suppliers run concurrently |
| CompletableFuture | 1500 ms | Suppliers run asynchronously |

The exact timing depends on the system.

## Concepts Demonstrated

| Concept | Demonstration |
|---|---|
| `Runnable` concept | Basic task model |
| `Callable` | Supplier tasks returning prices |
| `Future` | Stores supplier result |
| `Future.get()` | Retrieves result and blocks |
| ExecutorService | Thread pool |
| `supplyAsync()` | Asynchronous supplier calls |
| `thenApply()` | Adjusts Supplier A price |
| `thenCombine()` | Combines Supplier A and B |
| `allOf()` | Waits for all suppliers |
| `exceptionally()` | Handles Supplier C failure |
| Timing | Sequential vs concurrent |

## Why Async Is Faster

Each supplier takes approximately 1.5 seconds.

Sequential execution:

```text
1.5 + 1.5 + 1.5 ≈ 4.5 seconds
```

Concurrent execution:

```text
max(1.5, 1.5, 1.5) ≈ 1.5 seconds
```

The suppliers are independent, so they can run at the same time.

## Failure Handling

Supplier C intentionally throws an exception.

The CompletableFuture handles it using:

```java
exceptionally(error -> {
    return 0.0;
});
```

The application continues running instead of crashing.

## Project Integration

For the Scholarship Management Portal, CompletableFuture can be used for independent I/O operations.

Example:

```java
CompletableFuture<List<Scheme>> schemes =
        CompletableFuture.supplyAsync(
                schemeService::getAvailableSchemes
        );

CompletableFuture<List<Application>> applications =
        CompletableFuture.supplyAsync(
                applicationService::getApplications
        );
```

Independent service calls can then be combined into one report.

## Important Rule

Do not use asynchronous programming only because it looks faster.

Use it when independent operations spend significant time waiting, especially for:

- API calls
- Database calls
- File operations
- External notifications

## Git

```bash
git add "Daily Task/day-16-concurrency-essentials/"
git commit -m "Complete Day 16 Concurrency Essentials"
git push origin main
```

## Day 16 Completion

- [x] Callable
- [x] Future
- [x] ExecutorService
- [x] CompletableFuture
- [x] `supplyAsync()`
- [x] `thenApply()`
- [x] `thenCombine()`
- [x] `allOf()`
- [x] `exceptionally()`
- [x] Sequential timing
- [x] Concurrent timing
- [x] Failure handled without crashing