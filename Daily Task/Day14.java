
import java.util.*;
import java.util.stream.*;

class Order {
    private int orderId;
    private String customer;
    private String category;
    private String status;
    private double amount;
    private List<String> products;

    Order(int orderId, String customer, String category,
          String status, double amount, List<String> products) {
        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.status = status;
        this.amount = amount;
        this.products = products;
    }

    String getCustomer() {
        return customer;
    }

    String getCategory() {
        return category;
    }

    String getStatus() {
        return status;
    }

    double getAmount() {
        return amount;
    }

    List<String> getProducts() {
        return products;
    }
}

public class SalesAnalytics {

    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();

        String[] customers = {
            "Arun", "Priya", "Kumar", "Arun", "Priya"
        };

        String[] categories = {
            "Electronics", "Clothing", "Electronics",
            "Furniture", "Clothing"
        };

        String[] statuses = {
            "DELIVERED", "PENDING", "DELIVERED",
            "CANCELLED", "DELIVERED"
        };

        for (int i = 0; i < 1000; i++) {
            orders.add(new Order(
                i + 1,
                customers[i % 5],
                categories[i % 5],
                statuses[i % 5],
                1000 + (i % 10) * 500,
                Arrays.asList("ProductA", "ProductB")
            ));
        }

        System.out.println("--- REVENUE BY CATEGORY ---");

        Map<String, Double> revenue =
            orders.stream().collect(
                Collectors.groupingBy(
                    Order::getCategory,
                    Collectors.summingDouble(Order::getAmount)
                )
            );

        revenue.forEach((category, amount) ->
            System.out.println(category + ": Rs." + amount)
        );

        System.out.println("\n--- TOP 3 CUSTOMERS ---");

        Map<String, Double> customerRevenue =
            orders.stream().collect(
                Collectors.groupingBy(
                    Order::getCustomer,
                    Collectors.summingDouble(Order::getAmount)
                )
            );

        customerRevenue.entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue()
                .reversed())
            .limit(3)
            .forEach(System.out::println);

        System.out.println("\n--- PARTITION BY STATUS ---");

        Map<Boolean, List<Order>> partition =
            orders.stream().collect(
                Collectors.partitioningBy(
                    o -> o.getStatus().equals("DELIVERED")
                )
            );

        System.out.println("Delivered: " + partition.get(true).size());
        System.out.println("Not delivered: " + partition.get(false).size());

        System.out.println("\n--- AVERAGE BASKET SIZE ---");

        double averageBasketSize =
            orders.stream()
                .mapToInt(o -> o.getProducts().size())
                .average()
                .orElse(0);

        System.out.println(averageBasketSize);

        System.out.println("\n--- PRODUCT LIST ---");

        String productList = orders.stream()
            .flatMap(o -> o.getProducts().stream())
            .distinct()
            .collect(Collectors.joining(", "));

        System.out.println(productList);

        System.out.println("\n--- SEQUENTIAL VS PARALLEL ---");

        long start = System.nanoTime();

        double sequential = orders.stream()
            .mapToDouble(o -> Math.sqrt(o.getAmount()))
            .sum();

        long sequentialTime = System.nanoTime() - start;

        start = System.nanoTime();

        double parallel = orders.parallelStream()
            .mapToDouble(o -> Math.sqrt(o.getAmount()))
            .sum();

        long parallelTime = System.nanoTime() - start;

        System.out.println("Sequential result: " + sequential);
        System.out.println("Parallel result: " + parallel);
        System.out.println("Sequential time: " + sequentialTime + " ns");
        System.out.println("Parallel time: " + parallelTime + " ns");
    }
}
