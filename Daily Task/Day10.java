
public class MemoryLab {

    static long startTime;

    static void recursiveMethod() {
        recursiveMethod();
    }

    static void testStringConcatenation() {
        startTime = System.nanoTime();

        String result = "";
        for (int i = 0; i < 10000; i++) {
            result += "A";
        }

        long endTime = System.nanoTime();
        System.out.println("String += time: " +
                (endTime - startTime) / 1_000_000 + " ms");
    }

    static void testStringBuilder() {
        startTime = System.nanoTime();

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            result.append("A");
        }

        long endTime = System.nanoTime();
        System.out.println("StringBuilder time: " +
                (endTime - startTime) / 1_000_000 + " ms");
    }

    public static void main(String[] args) {

        System.out.println("--- INTEGER CACHE ---");

        Integer a = 100;
        Integer b = 100;

        Integer x = 200;
        Integer y = 200;

        System.out.println("100 == 100: " + (a == b));
        System.out.println("200 == 200: " + (x == y));
        System.out.println("Use equals(): " + x.equals(y));

        System.out.println("\n--- STRING PERFORMANCE ---");
        testStringConcatenation();
        testStringBuilder();

        System.out.println("\n--- STACK OVERFLOW TEST ---");
        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError occurred!");
        }

        System.out.println("\n--- HEAP MEMORY TEST ---");
        Runtime runtime = Runtime.getRuntime();

        System.out.println("Maximum Heap: " +
                runtime.maxMemory() / (1024 * 1024) + " MB");

        try {
            byte[] memory = new byte[20 * 1024 * 1024];
            System.out.println("Allocated 20 MB successfully");
        } catch (OutOfMemoryError e) {
            System.out.println("OutOfMemoryError occurred!");
        }

        System.out.println("\nMemory Lab completed.");
    }
}
