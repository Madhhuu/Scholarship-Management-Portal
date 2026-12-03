abstract class Payment {

    abstract void pay(double amount);

    // Method overloading
    void pay(double amount, String note) {
        System.out.println("Payment: ₹" + amount + " - " + note);
    }
}

interface Refundable {
    void refund(double amount);
}

class CardPayment extends Payment implements Refundable {

    @Override
    void pay(double amount) {
        System.out.println("Card Payment: ₹" + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Card Refund: ₹" + amount);
    }
}

class UPIPayment extends Payment implements Refundable {

    @Override
    void pay(double amount) {
        System.out.println("UPI Payment: ₹" + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("UPI Refund: ₹" + amount);
    }
}

class CashPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Cash Payment: ₹" + amount);
    }
}

public class PaymentDemo {

    public static void main(String[] args) {

        // Runtime polymorphism
        Payment card = new CardPayment();
        Payment upi = new UPIPayment();
        Payment cash = new CashPayment();

        card.pay(1000);
        upi.pay(500);
        cash.pay(300);

        // Method overloading
        card.pay(1000, "Online Purchase");

        // Interface
        Refundable refund = new CardPayment();
        refund.refund(200);
    }
}