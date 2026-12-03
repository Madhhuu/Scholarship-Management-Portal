
import java.io.*;
import java.util.*;

class Pair<K, V> {
    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void display() {
        System.out.println("Key: " + key);
        System.out.println("Value: " + value);
    }
}

class Box<T extends Number> {
    private T value;

    Box(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

class DemoResource implements AutoCloseable {
    private String name;

    DemoResource(String name) {
        this.name = name;
        System.out.println(name + " opened");
    }

    public void close() {
        System.out.println(name + " closed");
    }
}

public class GenericToolkit {

    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static void displayNumbers(List<? extends Number> numbers) {
        for (Number n : numbers) {
            System.out.println(n);
        }
    }

    public static void addIntegers(List<? super Integer> numbers) {
        numbers.add(100);
        numbers.add(200);
    }

    public static void main(String[] args) {

        System.out.println("--- PAIR ---");
        Pair<Integer, String> pair = new Pair<>(101, "Laptop");
        pair.display();

        System.out.println("\n--- BOX ---");
        Box<Double> box = new Box<>(99.5);
        System.out.println("Value: " + box.getValue());

        System.out.println("\n--- MAXIMUM ---");
        System.out.println(max(25, 50));

        System.out.println("\n--- UPPER BOUNDED WILDCARD ---");
        List<Integer> values = Arrays.asList(10, 20, 30);
        displayNumbers(values);

        System.out.println("\n--- LOWER BOUNDED WILDCARD ---");
        List<Number> numberList = new ArrayList<>();
        addIntegers(numberList);
        System.out.println(numberList);

        System.out.println("\n--- CSV READING ---");
        try (BufferedReader reader =
                 new BufferedReader(new FileReader("products.csv"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        System.out.println("\n--- RESOURCE CLOSING ---");
        try (DemoResource a = new DemoResource("Resource A");
             DemoResource b = new DemoResource("Resource B")) {
            System.out.println("Using resources");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
