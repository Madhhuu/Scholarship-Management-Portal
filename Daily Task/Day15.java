
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Subscription {
    private String customerName;
    private LocalDate expiryDate;

    Subscription(String customerName, LocalDate expiryDate) {
        this.customerName = customerName;
        this.expiryDate = expiryDate;
    }

    String getCustomerName() {
        return customerName;
    }

    LocalDate getExpiryDate() {
        return expiryDate;
    }
}

class SubscriptionNotFoundException extends RuntimeException {
    SubscriptionNotFoundException(String message) {
        super(message);
    }
}

class SubscriptionService {

    private Map<Integer, Subscription> subscriptions =
        new HashMap<>();

    void addSubscription(int id, Subscription subscription) {
        subscriptions.put(id, subscription);
    }

    Optional<Subscription> findSubscription(int id) {
        return Optional.ofNullable(subscriptions.get(id));
    }

    Subscription getRequiredSubscription(int id) {
        return findSubscription(id).orElseThrow(
            () -> new SubscriptionNotFoundException(
                "Subscription not found for ID: " + id
            )
        );
    }
}

public class SubscriptionCalculator {

    public static void main(String[] args) {

        SubscriptionService service = new SubscriptionService();

        LocalDate today = LocalDate.now();

        service.addSubscription(
            101,
            new Subscription("Arun", today.plusDays(20))
        );

        service.addSubscription(
            102,
            new Subscription("Priya", today.minusDays(3))
        );

        try {
            Subscription subscription =
                service.getRequiredSubscription(101);

            System.out.println("--- SUBSCRIPTION DETAILS ---");
            System.out.println("Customer: " +
                subscription.getCustomerName());

            LocalDate expiry = subscription.getExpiryDate();

            System.out.println("Expiry Date: " + expiry);

            long daysRemaining =
                ChronoUnit.DAYS.between(today, expiry);

            System.out.println("Days Remaining: " + daysRemaining);

            if (daysRemaining < 0 && daysRemaining >= -7) {
                System.out.println("Subscription is in grace period.");
            } else if (daysRemaining < -7) {
                System.out.println("Subscription has expired.");
            } else {
                System.out.println("Subscription is active.");
            }

            System.out.println("\n--- DATE AND TIME ZONES ---");

            ZonedDateTime indiaTime =
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

            ZonedDateTime utcTime =
                indiaTime.withZoneSameInstant(ZoneId.of("UTC"));

            System.out.println("IST: " + indiaTime);
            System.out.println("UTC: " + utcTime);

            System.out.println("\n--- OPTIONAL EXAMPLE ---");

            Optional<Subscription> result =
                service.findSubscription(102);

            result.ifPresent(s ->
                System.out.println(
                    "Found subscription for " + s.getCustomerName()
                )
            );

            System.out.println("\n--- MISSING SUBSCRIPTION ---");

            service.getRequiredSubscription(999);

        } catch (SubscriptionNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
