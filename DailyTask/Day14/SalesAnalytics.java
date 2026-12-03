import java.util.*;
import java.util.stream.*;

class Order {
    private final int id;
    private final String customer;
    private final String category;
    private final List<String> products;
    private final double amount;
    private final String status;

    public Order(int id, String customer, String category,
                 List<String> products, double amount, String status) {
        this.id = id;
        this.customer = customer;
        this.category = category;
        this.products = products;
        this.amount = amount;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getProducts() {
        return products;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public boolean isCompleted() {
        return status.equals("COMPLETED");
    }

    @Override
    public String toString() {
        return id + " | " + customer + " | " +
                category + " | ₹" + amount + " | " + status;
    }
}

public class SalesAnalytics {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
                new Order(1, "Arun", "Electronics",
                        Arrays.asList("Laptop", "Mouse"), 55000, "COMPLETED"),

                new Order(2, "Divya", "Fashion",
                        Arrays.asList("Shoes", "Bag"), 5000, "COMPLETED"),

                new Order(3, "Arun", "Electronics",
                        Arrays.asList("Phone"), 25000, "PENDING"),

                new Order(4, "Kavin", "Home",
                        Arrays.asList("Chair", "Table"), 12000, "COMPLETED"),

                new Order(5, "Divya", "Fashion",
                        Arrays.asList("Watch"), 4000, "CANCELLED"),

                new Order(6, "Meena", "Electronics",
                        Arrays.asList("Headphones", "Keyboard"), 7000, "COMPLETED"),

                new Order(7, "Kavin", "Home",
                        Arrays.asList("Lamp"), 3000, "COMPLETED"),

                new Order(8, "Arun", "Fashion",
                        Arrays.asList("Shirt"), 2500, "COMPLETED")
        );

        // 1. filter()
        System.out.println("Completed Orders:");

        orders.stream()
                .filter(Order::isCompleted)
                .forEach(System.out::println);

        // 2. map()
        System.out.println("\nCustomer Names:");

        orders.stream()
                .map(Order::getCustomer)
                .distinct()
                .forEach(System.out::println);

        // 3. Revenue by category
        System.out.println("\nRevenue by Category:");

        Map<String, Double> revenueByCategory =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getCategory,
                                Collectors.summingDouble(Order::getAmount)
                        ));

        revenueByCategory.forEach(
                (category, revenue) ->
                        System.out.println(category + " = ₹" + revenue)
        );

        // 4. Top 3 customers
        System.out.println("\nTop 3 Customers:");

        Map<String, Double> customerRevenue =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(Order::getAmount)
                        ));

        customerRevenue.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(System.out::println);

        // 5. Partition by status
        System.out.println("\nCompleted / Not Completed:");

        Map<Boolean, List<Order>> partitioned =
                orders.stream()
                        .collect(Collectors.partitioningBy(
                                Order::isCompleted
                        ));

        System.out.println("Completed: " +
                partitioned.get(true).size());

        System.out.println("Not Completed: " +
                partitioned.get(false).size());

        // 6. Average basket size
        double averageBasket =
                orders.stream()
                        .mapToInt(order -> order.getProducts().size())
                        .average()
                        .orElse(0);

        System.out.println("\nAverage Basket Size: "
                + averageBasket);

        // 7. Comma-joined product list
        String productList =
                orders.stream()
                        .flatMap(order -> order.getProducts().stream())
                        .distinct()
                        .sorted()
                        .collect(Collectors.joining(", "));

        System.out.println("\nProduct List:");
        System.out.println(productList);

        // 8. reduce()
        double totalRevenue =
                orders.stream()
                        .map(Order::getAmount)
                        .reduce(0.0, Double::sum);

        System.out.println("\nTotal Revenue: ₹" + totalRevenue);

        // 9. count()
        long completedCount =
                orders.stream()
                        .filter(Order::isCompleted)
                        .count();

        System.out.println("Completed Order Count: "
                + completedCount);

        // 10. anyMatch()
        boolean hasLargeOrder =
                orders.stream()
                        .anyMatch(order -> order.getAmount() > 50000);

        System.out.println("Order Above ₹50000: "
                + hasLargeOrder);

        // 11. toMap()
        Map<Integer, String> orderCustomerMap =
                orders.stream()
                        .collect(Collectors.toMap(
                                Order::getId,
                                Order::getCustomer
                        ));

        System.out.println("\nOrder to Customer:");
        System.out.println(orderCustomerMap);

        // 12. summarizingDouble()
        DoubleSummaryStatistics statistics =
                orders.stream()
                        .collect(Collectors.summarizingDouble(
                                Order::getAmount
                        ));

        System.out.println("\nSales Summary:");
        System.out.println("Count: " + statistics.getCount());
        System.out.println("Sum: ₹" + statistics.getSum());
        System.out.println("Average: ₹" + statistics.getAverage());
        System.out.println("Minimum: ₹" + statistics.getMin());
        System.out.println("Maximum: ₹" + statistics.getMax());

        // 13. sorted() + limit()
        System.out.println("\nTop 3 Orders:");

        orders.stream()
                .sorted(Comparator.comparingDouble(
                        Order::getAmount).reversed())
                .limit(3)
                .forEach(System.out::println);

        // 14. Stream laziness
        System.out.println("\nStream Laziness:");

        orders.stream()
                .filter(order -> {
                    System.out.println("Filtering order "
                            + order.getId());
                    return order.getAmount() > 10000;
                })
                .limit(2)
                .forEach(order ->
                        System.out.println("Selected: " + order));

        // 15. Sequential vs Parallel
        System.out.println("\nSequential vs Parallel:");

        List<Integer> numbers = IntStream.rangeClosed(1, 10000)
                .boxed()
                .collect(Collectors.toList());

        long start = System.nanoTime();

        numbers.stream()
                .map(SalesAnalytics::heavyCalculation)
                .collect(Collectors.toList());

        long sequentialTime =
                System.nanoTime() - start;

        start = System.nanoTime();

        numbers.parallelStream()
                .map(SalesAnalytics::heavyCalculation)
                .collect(Collectors.toList());

        long parallelTime =
                System.nanoTime() - start;

        System.out.println("Sequential Time: "
                + sequentialTime + " ns");

        System.out.println("Parallel Time: "
                + parallelTime + " ns");
    }

    static int heavyCalculation(int number) {

        int result = number;

        for (int i = 0; i < 1000; i++) {
            result = (result * 31 + i) % 1000003;
        }

        return result;
    }
}