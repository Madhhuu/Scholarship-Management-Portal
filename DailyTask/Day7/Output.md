# Day 7 Output

## Program Output

```text
Catalogue:
Java Programming
Data Structures
Database Systems
Computer Networks

Unique Requests:
Java Programming
Database Systems

Normal Waitlist:
Student A
Student B
Student C

Priority Waitlist:
Faculty - Priority 1
Student - Priority 2
Student - Priority 2

After Removing Overdue Items:
[Book A, Book B]

Timing:
ArrayList get(i): <time> ns
LinkedList get(i): <time> ns
```

The exact timing values depend on the computer and JVM.

## Collection Choices

- ArrayList: used for the book catalogue.
- LinkedHashSet: removes duplicate requests while preserving order.
- ArrayDeque: handles the normal FIFO waitlist.
- PriorityQueue: gives faculty requests higher priority.
- Iterator: safely removes overdue items.

## Timing Table

| Operation | ArrayList | LinkedList |
|---|---|---|
| `get(i)` | Fast | Slower |
| Index-based access | Good | Poor |
| Sequential traversal | Good | Good |
| Frequent insertion/removal | Less suitable | More suitable |

## Acceptance Check

- List used for catalogue.
- Set used for duplicate removal.
- Queue used for waiting requests.
- PriorityQueue used for priority requests.
- Iterator.remove() used for safe removal.
- ArrayList and LinkedList timing tested.
- Collection choices are documented in comments.