import java.util.Scanner;

public class ATMSimulator {

    static final int CORRECT_PIN = 1234;
    static final int MAX_ATTEMPTS = 3;

    static double balance = 10000.00;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int attempts = 0;
        boolean authenticated = false;

        // PIN validation
        while (attempts < MAX_ATTEMPTS) {

            System.out.print("Enter your PIN: ");
            int pin = scanner.nextInt();

            attempts++;

            if (pin == CORRECT_PIN) {
                authenticated = true;
                System.out.println("PIN verified successfully.");
                break;
            }

            System.out.println("Invalid PIN.");

            if (attempts < MAX_ATTEMPTS) {
                System.out.println("Please try again.");
                continue;
            }

            System.out.println("Maximum attempts reached.");
        }

        if (!authenticated) {
            System.out.println("Account locked.");
            scanner.close();
            return;
        }

        int choice;

        // ATM menu
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf(
                        "Current Balance: ₹%.2f%n",
                        balance
                    );
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = scanner.nextDouble();

                    if (deposit <= 0) {
                        System.out.println("Invalid deposit amount.");
                        continue;
                    }

                    balance += deposit;

                    System.out.printf(
                        "₹%.2f deposited successfully.%n",
                        deposit
                    );
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawal = scanner.nextDouble();

                    if (withdrawal <= 0) {
                        System.out.println("Invalid withdrawal amount.");
                        continue;
                    }

                    if (withdrawal > balance) {
                        System.out.println("Insufficient balance.");
                        continue;
                    }

                    balance -= withdrawal;

                    System.out.printf(
                        "₹%.2f withdrawn successfully.%n",
                        withdrawal
                    );
                    break;

                case 4:
                    System.out.println("\n===== MINI STATEMENT =====");

                    String[] transactions = {
                        "ATM Card Transaction",
                        "Account Balance Updated",
                        "Transaction Completed"
                    };

                    for (String transaction : transactions) {
                        System.out.println("- " + transaction);
                    }

                    break;

                case 5:
                    System.out.println("Thank you for using the ATM.");
                    break;

                default:
                    System.out.println("Invalid menu option.");
                    continue;
            }

        } while (choice != 5);

        scanner.close();
    }
}