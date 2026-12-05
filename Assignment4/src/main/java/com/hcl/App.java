
package com.hcl;

public class App {

    public double calculateFinalPrice(double price, int quantity) {

        double discountRate;

        // Intentional logical defect for debugging practice
        if (quantity > 10) {
            discountRate = 0.10;
        } else {
            discountRate = 0.05;
        }

        double discount = price * discountRate;
        return price - discount;
    }

    public static void main(String[] args) {

        App calculator = new App();

        double finalPrice =
                calculator.calculateFinalPrice(1000, 10);

        System.out.println("Original Price: Rs. 1000");
        System.out.println("Quantity: 10");
        System.out.println("Final Price: Rs. " + finalPrice);
    }
}
