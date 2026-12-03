public class MonthlyUsageAnalyser {

    // Constants, no magic numbers
    static final int MONTHS = 12;
    static final int LOW_USAGE_LIMIT = 100;
    static final int MEDIUM_USAGE_LIMIT = 200;

    public static void main(String[] args) {

        // 1-D array for 12 months
        int[] monthlyUsage = {
            120, 150, 180, 210,
            170, 190, 220, 250,
            200, 160, 140, 130
        };

        int total = 0;
        int maximum = monthlyUsage[0];
        int minimum = monthlyUsage[0];

        // Calculate total, maximum and minimum
        for (int usage : monthlyUsage) {
            total += usage;

            if (usage > maximum) {
                maximum = usage;
            }

            if (usage < minimum) {
                minimum = usage;
            }
        }

        // Widening/type casting
        double average = (double) total / MONTHS;

        // Ternary operator
        char grade = average > MEDIUM_USAGE_LIMIT
                ? 'A'
                : average > LOW_USAGE_LIMIT
                    ? 'B'
                    : 'C';

        System.out.println("===== Monthly Usage Analysis =====");
        System.out.println("Total Usage   : " + total);
        System.out.println("Average Usage : " + average);
        System.out.println("Maximum Usage : " + maximum);
        System.out.println("Minimum Usage : " + minimum);
        System.out.println("Grade         : " + grade);

        // Narrowing conversion
        int roundedAverage = (int) average;
        System.out.println("Casted Average: " + roundedAverage);

        // Integer overflow
        int largeValue = Integer.MAX_VALUE;
        int overflowResult = largeValue + 1;

        System.out.println("\n===== Integer Overflow =====");
        System.out.println("Maximum int value : " + largeValue);
        System.out.println("After overflow    : " + overflowResult);

        // Fix overflow using long
        long safeValue = (long) Integer.MAX_VALUE + 1;

        System.out.println("Using long        : " + safeValue);

        // 2-D array for 3 houses
        int[][] houseUsage = {
            {120, 150, 180, 200},
            {100, 130, 160, 190},
            {140, 170, 210, 230}
        };

        System.out.println("\n===== Usage for 3 Houses =====");

        for (int house = 0; house < houseUsage.length; house++) {

            System.out.print("House " + (house + 1) + ": ");

            for (int usage : houseUsage[house]) {
                System.out.print(usage + " ");
            }

            System.out.println();
        }

        // Floating-point precision
        double value = 0.1 + 0.2;

        System.out.println("\n===== Floating-Point Precision =====");
        System.out.println("0.1 + 0.2 = " + value);
    }
}