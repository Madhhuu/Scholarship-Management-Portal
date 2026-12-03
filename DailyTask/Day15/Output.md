# Day 15: Optional & Date/Time Output

## Program

`SubscriptionCalculator.java`

## Sample Output

```text
Optional.of(): Hema
Optional.ofNullable(): Unknown
Optional.empty(): No Value

Found Subscription:
101 | Hema | Premium | Start: 2026-11-03

Plan using map(): Premium
Email using flatMap(): hema@example.com
orElse(): Unknown Customer
orElseGet(): Basic Plan

Subscription Details:
101 | Hema | Premium | Start: 2026-11-03
Expiry Date: 2027-05-03
Days Remaining: 151
Grace Period Ends: 2027-05-10
Subscription Period: 6 months

Local Date-Time:
2026-12-03T15:00:00

IST Time:
2026-12-03T15:00+05:30[Asia/Kolkata]
UTC Time:
2026-12-03T09:30Z[UTC]

Duration:
5 hours 30 minutes

Formatted Expiry Date:
03-05-2027

Exception: Subscription 999 not found
```

Dates and times depend on the day and system when the program is executed.

## Concepts Demonstrated

| Concept | Usage |
|---|---|
| `Optional.of()` | Known non-null value |
| `Optional.ofNullable()` | Possibly null value |
| `Optional.empty()` | Empty Optional |
| `map()` | Extract subscription plan |
| `flatMap()` | Extract optional email |
| `orElse()` | Default customer |
| `orElseGet()` | Lazy default value |
| `orElseThrow()` | Missing subscription |
| Custom exception | `SubscriptionNotFoundException` |
| `LocalDate` | Subscription dates |
| `LocalDateTime` | Login time |
| `ZonedDateTime` | IST/UTC |
| `Period` | Subscription period |
| `Duration` | Time difference |
| `DateTimeFormatter` | Date formatting |

## Important Rules

### Optional

Do:

```java
Optional<Application> findById(int id)
```

Avoid:

```java
Application findById(int id) {
    return null;
}
```

Do not normally use Optional as:

- Class fields
- Method parameters

Use Optional mainly when a method's result might be absent.

### Date and Time

Use:

```java
LocalDate
LocalDateTime
ZonedDateTime
```

Avoid:

```java
java.util.Date
```

## Project Refactoring

For the Scholarship Management Portal:

```java
public Optional<Application> findById(int id)
```

```java
public Optional<Student> findById(int id)
```

```java
public Optional<Scheme> findById(int id)
```

Use `java.time` for:

- Application due dates
- Verification timestamps
- Scholarship expiry
- Renewal dates
- Scheduled slots

## Git

```bash
git add "Daily Task/day-15-optional-date-time/"
git commit -m "Complete Day 15 Optional and Date Time"
git push origin main
```

## Day 15 Completion

- [x] Optional patterns
- [x] Null-safe lookup
- [x] Custom exception
- [x] Subscription expiry
- [x] Days remaining
- [x] Grace period
- [x] IST/UTC conversion
- [x] Period
- [x] Duration
- [x] Date formatting
- [x] No `java.util.Date`
- [x] No repository method returns null