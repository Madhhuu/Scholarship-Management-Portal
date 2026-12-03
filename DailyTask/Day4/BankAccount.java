import java.util.Objects;

public class BankAccount {

    private static int count = 0;

    private int accountNo;
    private String name;
    private double balance;

    // Constructor chaining
    public BankAccount() {
        this("Unknown", 0);
    }

    public BankAccount(String name) {
        this(name, 0);
    }

    public BankAccount(String name, double balance) {
        this.accountNo = ++count;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public void display() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Name      : " + name);
        System.out.println("Balance   : ₹" + balance);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BankAccount)) return false;

        BankAccount other = (BankAccount) obj;
        return accountNo == other.accountNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNo);
    }

    public static void main(String[] args) {

        BankAccount account =
                new BankAccount("Hema", 10000);

        account.display();

        System.out.println("\nDeposit ₹2000");
        account.deposit(2000);
        account.display();

        System.out.println("\nWithdraw ₹1500");
        account.withdraw(1500);
        account.display();

        System.out.println("\nHashCode: " + account.hashCode());
    }
}