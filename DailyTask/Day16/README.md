# Day 16: Concurrency Essentials

## Objective

Learn the basics of Java concurrency and asynchronous programming.

Topics covered:

- Threads
- ExecutorService
- Runnable
- Callable
- Future
- `Future.get()`
- CompletableFuture
- `supplyAsync()`
- `thenApply()`
- `thenCombine()`
- `allOf()`
- `exceptionally()`
- Sequential vs concurrent execution
- When asynchronous programming helps

## Task

Build a Price Aggregator that fetches prices from three simulated suppliers.

Each supplier should take around 1 to 2 seconds.

Implement the same operation in three ways:

1. Sequential execution
2. `ExecutorService` + `Callable`
3. `CompletableFuture`

Then compare execution times.

Also simulate one supplier failure and handle it without crashing the application.

## 1. Sequential Execution

The simplest approach calls each supplier one after another.

```text
Supplier A
   ↓
Wait
   ↓
Supplier B
   ↓
Wait
   ↓
Supplier C
```

If each supplier takes about 2 seconds, total time is around 6 seconds.

## 2. ExecutorService + Callable

`ExecutorService` manages a pool of threads.

`Callable` is similar to `Runnable`, but it:

- Returns a value.
- Allows checked exceptions.

Example:

```java id="w0n5mf"
Callable<Double> supplier =
        () -> fetchPrice("Supplier A");

Future<Double> result =
        executor.submit(supplier);
```

`Future.get()` retrieves the result.

Important:

```java id="q7f8nz"
future.get()
```

blocks until the task finishes.

## Runnable vs Callable

| Runnable | Callable |
|---|---|
| Does not return a value | Returns a value |
| `run()` | `call()` |
| Cannot throw checked exception directly | Can throw checked exception |
| Used for tasks without results | Used when a result is required |

## 3. CompletableFuture

`CompletableFuture` supports asynchronous operations without manually handling every thread.

Example:

```java id="qj0sxy"
CompletableFuture.supplyAsync(
        () -> fetchPrice("Supplier A")
);
```

## thenApply()

Transforms the result.

```java id="wq5h9c"
future.thenApply(price -> price * 1.18);
```

The next operation runs after the previous result is available.

## thenCombine()

Combines two independent asynchronous results.

```java id="p2l8vn"
futureA.thenCombine(
        futureB,
        Double::sum
);
```

## allOf()

Waits for multiple CompletableFuture operations.

```java id="3x7q