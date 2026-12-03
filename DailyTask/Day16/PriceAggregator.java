import java.util.*;
import java.util.concurrent.*;

public class PriceAggregator {

    static double fetchPrice(String supplier) throws Exception {

        System.out.println(
                Thread.currentThread().getName()
                        + " fetching from " + supplier
        );

        // Simulate slow external service
        Thread.sleep(1500);

        if (supplier.equals("Supplier C")) {
            throw new Exception("Supplier C is unavailable");
        }

        return switch (supplier) {
            case "Supplier A" -> 1000.0;
            case "Supplier B" -> 1200.0;
            default -> 900.0;
        };
    }

    // 1. Sequential execution
    static void sequential() {

        System.out.println("\n=== Sequential ===");

        long start = System.currentTimeMillis();

        try {
            double a = fetchPrice("Supplier A");
            double b = fetchPrice("Supplier B");

            double c;

            try {
                c = fetchPrice("Supplier C");
            } catch (Exception e) {
                System.out.println(
                        "Supplier C failed: "
                                + e.getMessage()
                );
                c = 0;
            }

            double total = a + b + c;

            System.out.println("Total Price: ₹" + total);

        } catch (Exception e) {
            System.out.println(
                    "Sequential error: " + e.getMessage()
            );
        }

        long time =
                System.currentTimeMillis() - start;

        System.out.println(
                "Sequential Time: " + time + " ms"
        );
    }

    // 2. ExecutorService + Callable
    static void executorVersion()
            throws Exception {

        System.out.println(
                "\n=== ExecutorService + Callable ==="
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        long start = System.currentTimeMillis();

        Callable<Double> supplierA =
                () -> fetchPrice("Supplier A");

        Callable<Double> supplierB =
                () -> fetchPrice("Supplier B");

        Callable<Double> supplierC =
                () -> fetchPrice("Supplier C");

        Future<Double> futureA =
                executor.submit(supplierA);

        Future<Double> futureB =
                executor.submit(supplierB);

        Future<Double> futureC =
                executor.submit(supplierC);

        double total = 0;

        total += futureA.get();
        total += futureB.get();

        try {
            total += futureC.get();
        } catch (ExecutionException e) {
            System.out.println(
                    "Supplier C failed: "
                            + e.getCause().getMessage()
            );
        }

        System.out.println("Total Price: ₹" + total);

        long time =
                System.currentTimeMillis() - start;

        System.out.println(
                "ExecutorService Time: "
                        + time + " ms"
        );

        executor.shutdown();
    }

    // 3. CompletableFuture
    static void completableFutureVersion()
            throws Exception {

        System.out.println(
                "\n=== CompletableFuture ==="
        );

        long start = System.currentTimeMillis();

        CompletableFuture<Double> futureA =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier A");
                    } catch (Exception e) {
                        throw new CompletionException(e);
                    }
                });

        CompletableFuture<Double> futureB =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier B");
                    } catch (Exception e) {
                        throw new CompletionException(e);
                    }
                });

        CompletableFuture<Double> futureC =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier C");
                    } catch (Exception e) {
                        throw new CompletionException(e);
                    }
                }).exceptionally(error -> {
                    System.out.println(
                            "Supplier C failed: "
                                    + error.getCause().getMessage()
                    );
                    return 0.0;
                });

        // thenApply()
        CompletableFuture<Double> adjustedA =
                futureA.thenApply(
                        price -> price * 1.10
                );

        // thenCombine()
        CompletableFuture<Double> combinedAB =
                adjustedA.thenCombine(
                        futureB,
                        Double::sum
                );

        // allOf()
        CompletableFuture<Void> all =
                CompletableFuture.allOf(
                        futureA,
                        futureB,
                        futureC
                );

        all.join();

        double total =
                combinedAB.join() + futureC.join();

        System.out.println(
                "Total Price: ₹" + total
        );

        long time =
                System.currentTimeMillis() - start;

        System.out.println(
                "CompletableFuture Time: "
                        + time + " ms"
        );
    }

    public static void main(String[] args)
            throws Exception {

        sequential();

        executorVersion();

        completableFutureVersion();

        System.out.println(
                "\nAll supplier operations completed."
        );
    }
}