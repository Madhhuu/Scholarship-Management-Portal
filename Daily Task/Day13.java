
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class Product {
    private String name;
    private String category;
    private double price;
    private boolean inStock;

    Product(String name, String category,
            double price, boolean inStock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.inStock = inStock;
    }

    String getName() {
        return name;
    }

    String getCategory() {
        return category;
    }

    double getPrice() {
        return price;
    }

    boolean isInStock() {
        return inStock;
    }

    public String toString() {
        return name + " | " + category +
               " | Rs." + price + " | In stock: " + inStock;
    }
}

public class ProductFilterEngine {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product("Laptop", "Electronics", 55000, true),
            new Product("Mouse", "Electronics", 500, true),
            new Product("Chair", "Furniture", 3000, false),
            new Product("Table", "Furniture", 7000, true),
            new Product("Keyboard", "Electronics", 1500, true)
        );

        Predicate<Product> affordable =
            p -> p.getPrice() < 10000;

        Predicate<Product> electronics =
            p -> p.getCategory().equals("Electronics");

        Predicate<Product> available =
            Product::isInStock;

        Predicate<Product> filter =
            affordable.and(electronics).and(available);

        System.out.println("--- FILTERED PRODUCTS ---");

        products.stream()
            .filter(filter)
            .forEach(System.out::println);

        System.out.println("\n--- FUNCTION TRANSFORMATION ---");

        Function<Product, String> productName =
            Product::getName;

        Function<String, String> upperCase =
            String::toUpperCase;

        products.stream()
            .map(productName.andThen(upperCase))
            .forEach(System.out::println);

        System.out.println("\n--- CONSUMER ---");

        Consumer<Product> display =
            System.out::println;

        products.forEach(display);

        System.out.println("\n--- SUPPLIER ---");

        Supplier<Product> defaultProduct =
            () -> new Product("Default Item",
                              "General", 1000, true);

        System.out.println(defaultProduct.get());
    }
}
