import java.io.*;
import java.util.*;

class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}

class Box<T extends Number> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public double getValue() {
        return value.doubleValue();
    }
}

class Resource implements AutoCloseable {

    private String name;

    public Resource(String name) {
        this.name = name;
        System.out.println("Opened: " + name);
    }

    @Override
    public void close() {
        System.out.println("Closed: " + name);
    }
}

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - ₹" + price;
    }
}

public class GenericToolkit {

    // Generic method with bounded type
    static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // ? extends: producer
    static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0;

        for (Number number : numbers) {
            sum += number.doubleValue();
        }

        return sum;
    }

    // ? super: consumer
    static void addNumbers(List<? super Integer> numbers) {
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
    }

    public static void main(String[] args) throws Exception {

        // Generic Pair
        Pair<Integer, String> pair =
                new Pair<>(101, "Java");

        System.out.println("Pair: " + pair);

        // Bounded generic class
        Box<Integer> box = new Box<>(100);

        System.out.println("Box value: " + box.getValue());

        // Generic max method
        System.out.println("Max: " + max(20, 50));

        // ? extends
        List<Integer> values =
                Arrays.asList(10, 20, 30);

        System.out.println("Sum: " + sumNumbers(values));

        // ? super
        List<Number> numbers = new ArrayList<>();

        addNumbers(numbers);

        System.out.println("Consumer list: " + numbers);

        // CSV reading using try-with-resources
        System.out.println("\nCSV Products:");

        String csv = "101,Laptop,55000\n"
                   + "102,Mouse,800\n"
                   + "103,Keyboard,1500";

        File file = new File("products.csv");

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(csv);
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Product product = new Product(
                        Integer.parseInt(data[0]),
                        data[1],
                        Double.parseDouble(data[2])
                );

                System.out.println(product);
            }
        }

        // AutoCloseable resources
        System.out.println("\nResource Close Order:");

        try (Resource first = new Resource("First");
             Resource second = new Resource("Second")) {

            System.out.println("Using resources...");
        }
    }
}