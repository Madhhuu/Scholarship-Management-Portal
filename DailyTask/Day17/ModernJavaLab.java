
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ModernJavaLab {

    // Sealed interface restricts which classes implement Shape
    sealed interface Shape permits Circle, Rectangle, Triangle {
    }

    // Records with compact constructors for validation
    record Circle(double radius) implements Shape {
        Circle {
            if (radius <= 0) {
                throw new IllegalArgumentException(
                    "Radius must be positive");
            }
        }
    }

    record Rectangle(double length, double width)
            implements Shape {
        Rectangle {
            if (length <= 0 || width <= 0) {
                throw new IllegalArgumentException(
                    "Length and width must be positive");
            }
        }
    }

    record Triangle(double base, double height)
            implements Shape {
        Triangle {
            if (base <= 0 || height <= 0) {
                throw new IllegalArgumentException(
                    "Base and height must be positive");
            }
        }
    }

    enum InvoiceStatus {
        PAID, PENDING, OVERDUE
    }

    // Pattern matching with switch
    static double calculateArea(Shape shape) {
        return switch (shape) {
            case Circle c ->
                Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                r.length() * r.width();

            case Triangle t ->
                0.5 * t.base() * t.height();
        };
    }

    // Switch expression
    static String statusMessage(InvoiceStatus status) {
        return switch (status) {
            case PAID -> "Invoice has been paid.";
            case PENDING -> "Invoice payment is pending.";
            case OVERDUE -> "Invoice payment is overdue.";
        };
    }

    public static void main(String[] args) {

        System.out.println("=== Modern Java Features Lab ===");

        // 1. Records, List.of(), var and pattern matching
        List<Shape> shapes = List.of(
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(8, 3)
        );

        System.out.println("\n1. Shape Areas:");

        for (var shape : shapes) {
            double area = calculateArea(shape);

            System.out.printf(
                "%s area = %.2f%n",
                shape.getClass().getSimpleName(),
                area
            );
        }

        // 2. Text block for invoice email
        String customer = "Hema Priya";
        int invoiceNumber = 1001;
        double amount = 2500.00;

        String invoiceEmail = """
            Hello %s,

            Your invoice #%d is ready.
            Amount: Rs. %.2f

            Thank you for your purchase.
            """.formatted(customer, invoiceNumber, amount);

        System.out.println("\n2. Invoice Email:");
        System.out.println(invoiceEmail);

        // 3. Immutable collections
        List<String> subjects =
            List.of("Java", "SQL", "Python");

        Set<String> skills =
            Set.of("Java", "Maven", "Git");

        Map<Integer, String> students =
            Map.of(101, "Hema", 102, "Priya");

        System.out.println("3. Immutable Collections:");
        System.out.println("Subjects: " + subjects);
        System.out.println("Skills: " + skills);
        System.out.println("Students: " + students);

        // Demonstrating UnsupportedOperationException
        try {
            subjects.add("Spring");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                "Cannot modify List.of(): "
                + e.getClass().getSimpleName()
            );
        }

        // 4. Modern String methods
        String rawName = "   Hema Priya   ";
        String cleanedName = rawName.strip();
        String blankInput = "     ";

        System.out.println("\n4. Modern String Methods:");
        System.out.println("After strip(): " + cleanedName);
        System.out.println("isBlank(): " + blankInput.isBlank());

        String topicText =
            "Records\nSealed Interfaces\nSwitch Expressions";

        System.out.println("lines():");
        topicText.lines().forEach(System.out::println);

        System.out.println(
            "repeat(): " + "Java ".repeat(3)
        );

        // 5. Switch expression with enum
        System.out.println("\n5. Invoice Status:");
        System.out.println(
            statusMessage(InvoiceStatus.PENDING)
        );

        // 6. Compact constructor validation
        System.out.println("\n6. Record Validation:");

        try {
            new Circle(-2);
        } catch (IllegalArgumentException e) {
            System.out.println(
                "Invalid circle rejected: " + e.getMessage()
            );
        }

        System.out.println("\nLab completed successfully.");
    }
}
