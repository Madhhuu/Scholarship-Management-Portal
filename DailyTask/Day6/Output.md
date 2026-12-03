# Day 6 Output

## Program Output

```text
Order processed successfully.
Remaining stock: 5
Audit: Order processing completed.

Error: Order processing failed
Cause: Insufficient stock for quantity: 15
Audit: Order processing completed.

Error: Order processing failed
Cause: Quantity must be greater than 0
Audit: Order processing completed.

Program continues normally.
```

## Concepts Demonstrated

- Checked exception: `InsufficientStockException`
- Unchecked exception: `InvalidQuantityException`
- `throw`
- `throws`
- Multi-catch
- Exception chaining
- `finally`
- Error recovery
- Program continuation

## AI Stack Trace Verification

### Stack Trace 1

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
    at OrderProcessor.calculate(OrderProcessor.java:25)
    at OrderProcessor.main(OrderProcessor.java:10)
```

AI explanation:

- The exception is `ArithmeticException`.
- Division by zero caused the error.
- The error occurred in `calculate()`.
- `main()` called `calculate()`.

Verification:

- Correct. The stack trace points to `calculate()` as the location where the exception occurred.
- The root cause is division by zero.

### Stack Trace 2

```text
Exception in thread "main" java.lang.NullPointerException
    at OrderProcessor.process(OrderProcessor.java:30)
    at OrderProcessor.main(OrderProcessor.java:12)
```

AI explanation:

- The exception is `NullPointerException`.
- A null reference was used in `process()`.
- `main()` called `process()`.

Verification:

- Correct. The exception occurs inside `process()`.
- The exact null object must be identified by checking line 30.

## Conclusion

The task demonstrated Java exception handling and AI-assisted debugging.

The program handles errors without stopping unexpectedly, preserves exception causes, and performs audit logging using `finally`.