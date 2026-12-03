import java.util.*;
import java.util.function.*;

class Product {
    private final int id;
    private final String name;
    private final String category;
    private final double price;
    private final boolean inStock;

    public Product(int id, String name, String category,
                   double price, boolean inStock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.inStock = inStock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isInStock() {
        return inStock;
    }

    @Override
    public String toString() {
        return name + " | " + category +
                " | ₹" + price +
                " | In Stock: " + inStock;
    }
}

@FunctionalInterface
interface ProductChecker {
    boolean check(Product product);
}

public class FilterEngine {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", "Electronics", 55000, true),
                new Product(2, "Phone", "Electronics", 25000, true),
                new Product(3, "Headphones", "Electronics", 1500, false),
                new Product(4, "Shoes", "Fashion", 2500, true),
                new Product(5, "Watch", "Fashion", 4000, true)
        );

        // Predicate 1: price
        Predicate<Product> priceFilter =
                product -> product.getPrice() > 2000;

        // Predicate 2: category
        Predicate<Product> categoryFilter =
                product -> product.getCategory().equals("Electronics");

        // Predicate 3: stock
        Predicate<Product> stockFilter =
                Product::isInStock;

        // Predicate composition
        Predicate<Product> finalFilter =
                priceFilter
                        .and(categoryFilter)
                        .and(stockFilter);

        System.out.println("Filtered Products:");

        Consumer<Product> printer =
                System.out::println;

        products.stream()
                .filter(finalFilter)
                .forEach(printer);

        // Predicate OR
        Predicate<Product> electronicsOrFashion =
                product -> product.getCategory().equals("Electronics")
                        || product.getCategory().equals("Fashion");

        System.out.println("\nElectronics OR Fashion:");

        products.stream()
                .filter(electronicsOrFashion)
                .forEach(System.out::println);

        // Predicate negate
        Predicate<Product> outOfStock =
                stockFilter.negate();

        System.out.println("\nOut of Stock:");

        products.stream()
                .filter(outOfStock)
                .forEach(System.out::println);

        // Function chain
        Function<Product, String> getName =
                Product::getName;

        Function<String, String> makeUpperCase =
                String::toUpperCase;

        Function<Product, String> productName =
                getName.andThen(makeUpperCase);

        System.out.println("\nProduct Names:");

        products.stream()
                .map(productName)
                .forEach(System.out::println);

        // Supplier
        Supplier<Product> defaultProduct =
                () -> new Product(
                        99,
                        "Default Product",
                        "General",
                        500,
                        true
                );

        System.out.println("\nSupplier Product:");
        System.out.println(defaultProduct.get());

        // Custom functional interface
        ProductChecker expensiveProduct =
                product -> product.getPrice() > 3000;

        System.out.println("\nProducts Above ₹3000:");

        products.stream()
                .filter(expensiveProduct::check)
                .forEach(System.out::println);

        // Effectively-final capture
        String selectedCategory = "Fashion";

        Predicate<Product> categoryCheck =
                product -> product.getCategory().equals(selectedCategory);

        System.out.println("\nSelected Category: " + selectedCategory);

        products.stream()
                .filter(categoryCheck)
                .forEach(System.out::println);
    }
}