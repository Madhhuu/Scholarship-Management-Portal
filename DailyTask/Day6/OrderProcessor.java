class InsufficientStockException extends Exception {
    public InsufficientStockException(String message) {
        super(message);
    }
}

class InvalidQuantityException extends RuntimeException {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

public class OrderProcessor {

    static void processOrder(int stock, int quantity)
            throws InsufficientStockException {

        try {
            if (quantity <= 0) {
                throw new InvalidQuantityException("Quantity must be greater than 0");
            }

            if (quantity > stock) {
                throw new InsufficientStockException(
                        "Insufficient stock for quantity: " + quantity);
            }

            System.out.println("Order processed successfully.");
            System.out.println("Remaining stock: " + (stock - quantity));

        } catch (InvalidQuantityException | InsufficientStockException e) {

            Exception error = new Exception("Order processing failed", e);

            System.out.println("Error: " + error.getMessage());
            System.out.println("Cause: " + error.getCause().getMessage());

        } finally {
            System.out.println("Audit: Order processing completed.");
            System.out.println();
        }
    }

    public static void main(String[] args) {

        try {
            processOrder(10, 5);
            processOrder(10, 15);
            processOrder(10, 0);

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        System.out.println("Program continues normally.");
    }
}