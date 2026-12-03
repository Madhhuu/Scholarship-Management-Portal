import java.util.*;

public class MemoryLab {

    // Experiment 1: StackOverflowError
    static int depth = 0;

    static void recursionTest() {
        depth++;
        recursionTest();
    }

    // Experiment 2: OutOfMemoryError
    static void memoryTest() {
        List<byte[]> memory = new ArrayList<>();

        try {
            while (true) {
                memory.add(new byte[1024 * 1024]);
                System.out.println("Allocated: " + memory.size() + " MB");
            }
        } catch (OutOfMemoryError e) {
            System.out.println("OutOfMemoryError reached.");
        }
    }

    // Experiment 3: String vs StringBuilder
    static void stringTest() {

        int count = 10000;

        long start = System.nanoTime();

        String text = "";

        for (int i = 0; i < count; i++) {
            text += i;
        }

        long stringTime = System.nanoTime() - start;

        start = System.nanoTime();

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < count; i++) {
            builder.append(i);
        }

        long builderTime = System.nanoTime() - start;

        System.out.println("String += time: " + stringTime + " ns");
        System.out.println("StringBuilder time: " + builderTime + " ns");
    }

    // Experiment 4: GC
    static void gcTest() {

        for (int i = 0; i < 100000; i++) {
            byte[] data = new byte[1024];
        }

        System.gc();

        System.out.println("GC requested.");
        System.out.println("Run with -Xlog:gc to view GC logs.");
    }

    // Experiment 5: Integer cache
    static void integerCacheTest() {

        Integer a = 100;
        Integer b = 100;

        Integer c = 200;
        Integer d = 200;

        System.out.println("100 using == : " + (a == b));
        System.out.println("200 using == : " + (c == d));

        System.out.println("200 using equals(): " + c.equals(d));
    }

    public static void main(String[] args) {

        System.out.println("Experiment 1: Stack");
        try {
            recursionTest();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError at depth: " + depth);
        }

        System.out.println("\nExperiment 2: Heap");
        // Uncomment to test with -Xmx64m
        // memoryTest();

        System.out.println("\nExperiment 3: String Performance");
        stringTest();

        System.out.println("\nExperiment 4: Garbage Collection");
        gcTest();

        System.out.println("\nExperiment 5: Integer Cache");
        integerCacheTest();
    }
}