import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Subscription {
    private final int id;
    private final String customer;
    private final String plan;
    private final LocalDate startDate;
    private final int durationMonths;
    private final String email;

    public Subscription(int id, String customer, String plan,
                        LocalDate startDate, int durationMonths,
                        String email) {
        this.id = id;
        this.customer = customer;
        this.plan = plan;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getPlan() {
        return plan;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }

    public LocalDate getExpiryDate() {
        return startDate.plusMonths(durationMonths);
    }

    @Override
    public String toString() {
        return id + " | " + customer + " | " +
                plan + " | Start: " + startDate;
    }
}

class SubscriptionNotFoundException extends RuntimeException {
    public SubscriptionNotFoundException(String message) {
        super(message);
    }
}

class SubscriptionRepository {

    private final Map<Integer, Subscription> subscriptions =
            new HashMap<>();

    public void save(Subscription subscription) {
        subscriptions.put(
                subscription.getId(),
                subscription
        );
    }

    // No null return
    public Optional<Subscription> findById(int id) {
        return Optional.ofNullable(
                subscriptions.get(id)
        );
    }
}

public class SubscriptionCalculator {

    public static void main(String[] args) {

        SubscriptionRepository repository =
                new SubscriptionRepository();

        LocalDate today = LocalDate.now();

        repository.save(
                new Subscription(
                        101,
                        "Hema",
                        "Premium",
                        today.minusMonths(1),
                        6,
                        "hema@example.com"
                )
        );

        repository.save(
                new Subscription(
                        102,
                        "Arun",
                        "Basic",
                        today,
                        3,
                        null
                )
        );

        // 1. Optional.of()
        Optional<String> fixedName =
                Optional.of("Hema");

        System.out.println("Optional.of(): "
                + fixedName.get());

        // 2. Optional.ofNullable()
        String possibleName = null;

        Optional<String> safeName =
                Optional.ofNullable(possibleName);

        System.out.println("Optional.ofNullable(): "
                + safeName.orElse("Unknown"));

        // 3. Optional.empty()
        Optional<String> emptyValue =
                Optional.empty();

        System.out.println("Optional.empty(): "
                + emptyValue.orElse("No Value"));

        // 4. Find subscription
        Optional<Subscription> optionalSubscription =
                repository.findById(101);

        System.out.println("\nFound Subscription:");

        optionalSubscription.ifPresent(
                System.out::println
        );

        // 5. Optional.map()
        String plan =
                optionalSubscription
                        .map(Subscription::getPlan)
                        .orElse("No Plan");

        System.out.println("Plan using map(): "
                + plan);

        // 6. Optional.flatMap()
        String email =
                optionalSubscription
                        .flatMap(Subscription::getEmail)
                        .orElse("Email Not Available");

        System.out.println("Email using flatMap(): "
                + email);

        // 7. orElse()
        String customer =
                repository.findById(999)
                        .map(Subscription::getCustomer)
                        .orElse("Unknown Customer");

        System.out.println("orElse(): "
                + customer);

        // 8. orElseGet()
        String defaultPlan =
                repository.findById(999)
                        .map(Subscription::getPlan)
                        .orElseGet(() -> "Basic Plan");

        System.out.println("orElseGet(): "
                + defaultPlan);

        // 9. Expiry date
        Subscription subscription =
                repository.findById(101)
                        .orElseThrow(
                                () -> new SubscriptionNotFoundException(
                                        "Subscription 101 not found"
                                )
                        );

        LocalDate expiryDate =
                subscription.getExpiryDate();

        System.out.println("\nSubscription Details:");
        System.out.println(subscription);

        System.out.println("Expiry Date: "
                + expiryDate);

        // 10. Days remaining
        long daysRemaining =
                ChronoUnit.DAYS.between(
                        today,
                        expiryDate
                );

        System.out.println("Days Remaining: "
                + daysRemaining);

        // 11. Grace period
        LocalDate gracePeriodEnd =
                expiryDate.plusDays(7);

        System.out.println("Grace Period Ends: "
                + gracePeriodEnd);

        // 12. Period
        Period subscriptionPeriod =
                Period.between(
                        subscription.getStartDate(),
                        expiryDate
                );

        System.out.println("Subscription Period: "
                + subscriptionPeriod.getMonths()
                + " months");

        // 13. LocalDateTime
        LocalDateTime loginTime =
                LocalDateTime.now();

        System.out.println("\nLocal Date-Time:");
        System.out.println(loginTime);

        // 14. ZonedDateTime
        ZonedDateTime istTime =
                ZonedDateTime.now(
                        ZoneId.of("Asia/Kolkata")
                );

        ZonedDateTime utcTime =
                istTime.withZoneSameInstant(
                        ZoneId.of("UTC")
                );

        System.out.println("\nIST Time:");
        System.out.println(istTime);

        System.out.println("UTC Time:");
        System.out.println(utcTime);

        // 15. Duration
        ZonedDateTime startTime =
                istTime;

        ZonedDateTime endTime =
                istTime.plusHours(5)
                        .plusMinutes(30);

        Duration duration =
                Duration.between(
                        startTime,
                        endTime
                );

        System.out.println("\nDuration:");
        System.out.println(
                duration.toHours()
                        + " hours "
                        + duration.toMinutesPart()
                        + " minutes"
        );

        // 16. DateTimeFormatter
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy"
                );

        System.out.println("\nFormatted Expiry Date:");
        System.out.println(
                expiryDate.format(formatter)
        );

        // 17. Missing subscription
        try {
            repository.findById(999)
                    .orElseThrow(
                            () -> new SubscriptionNotFoundException(
                                    "Subscription 999 not found"
                            )
                    );
        } catch (SubscriptionNotFoundException e) {
            System.out.println("\nException: "
                    + e.getMessage());
        }
    }
}