# Day 14: Streams API Output

## Program

`SalesAnalytics.java`

## Sample Output

```text
Completed Orders:
1 | Arun | Electronics | ₹55000.0 | COMPLETED
2 | Divya | Fashion | ₹5000.0 | COMPLETED
4 | Kavin | Home | ₹12000.0 | COMPLETED
6 | Meena | Electronics | ₹7000.0 | COMPLETED
7 | Kavin | Home | ₹3000.0 | COMPLETED
8 | Arun | Fashion | ₹2500.0 | COMPLETED

Customer Names:
Arun
Divya
Kavin
Meena

Revenue by Category:
Electronics = ₹87000.0
Fashion = ₹11500.0
Home = ₹15000.0

Top 3 Customers:
Arun=82500.0
Kavin=15000.0
Divya=9000.0

Completed / Not Completed:
Completed: 6
Not Completed: 2

Average Basket Size: 1.625

Product List:
Bag, Chair, Headphones, Keyboard, Laptop, Lamp, Mouse, Phone, Shirt, Shoes, Table, Watch

Total Revenue: ₹113500.0
Completed Order Count: 6
Order Above ₹50000: true

Order to Customer:
{1=Arun, 2=Divya, 3=Arun, 4=Kavin, 5=Divya, 6=Meena, 7=Kavin, 8=Arun}

Sales Summary:
Count: 8
Sum: ₹113500.0
Average: ₹14187.5
Minimum: ₹2500.0
Maximum: ₹55000.0

Top 3 Orders:
1 | Arun | Electronics | ₹55000.0 | COMPLETED
3 | Arun | Electronics | ₹25000.0 | PENDING
4 | Kavin | Home | ₹12000.0 | COMPLETED
```

The sequential and parallel execution times will vary between systems.

## Concepts Demonstrated

| Stream Feature | Usage |
|---|---|
| `filter()` | Completed orders |
| `map()` | Customer names |
| `flatMap()` | Product list |
| `sorted()` | Top orders |
| `distinct()` | Unique customers/products |
| `limit()` | Top 3 |
| `reduce()` | Total revenue |
| `count()` | Completed orders |
| `anyMatch()` | Large order check |
| `collect()` | Result collection |
| `groupingBy()` | Revenue by category |
| `partitioningBy()` | Completed/not completed |
| `toMap()` | Order ID to customer |
| `joining()` | Product list |
| `summarizingDouble()` | Sales statistics |
| `parallelStream()` | Performance comparison |

## Important Observation

Parallel streams do not always run faster.

The result depends on:

- Number of elements
- CPU cores
- Operation complexity
- Thread-management overhead
- System load

Always measure before choosing parallel streams.

## Project Report Refactoring

The Scholarship Management Portal reports should use Streams.

Examples:

```java
applications.stream()
        .collect(Collectors.groupingBy(
                Application::getStatus,
                Collectors.counting()
        ));
```

```java
applications.stream()
        .map(Application::getScheme)
        .distinct()
        .collect(Collectors.toList());
```

```java
applications.stream()
        .collect(Collectors.partitioningBy(
                Application::isVerified
        ));
```

Avoid modifying external collections inside stream operations.

## Git

```bash
git add "Daily Task/day-14-streams-api/"
git commit -m "Complete Day 14 Streams API"
git push origin main
```

## Day 14 Completion

- [x] Stream creation
- [x] Intermediate operations
- [x] Terminal operations
- [x] Collectors API
- [x] `groupingBy`
- [x] `partitioningBy`
- [x] `toMap`
- [x] `joining`
- [x] `summarizingDouble`
- [x] Laziness
- [x] Sequential and parallel streams
- [x] No external mutation inside streams