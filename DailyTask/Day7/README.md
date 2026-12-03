# Day 7: Collections Framework - Part 1

## Objective

Learn how to choose and use Java collection types for storing and processing data.

## Topics Covered

- List
- Set
- Queue
- ArrayList
- LinkedList
- HashSet
- LinkedHashSet
- TreeSet
- ArrayDeque
- PriorityQueue
- for-each loop
- Iterator
- ListIterator
- Iterator.remove()
- ConcurrentModificationException
- ArrayList vs LinkedList performance

## Collection Selection

| Collection | Purpose |
|---|---|
| ArrayList | Ordered data with fast index access |
| LinkedList | Frequent insertion and deletion |
| HashSet | Unique elements without guaranteed order |
| LinkedHashSet | Unique elements with insertion order |
| TreeSet | Unique elements in sorted order |
| ArrayDeque | Fast queue operations |
| PriorityQueue | Processes elements based on priority |

## Practical Task: Library Waitlist

Create a library waitlist system.

### Requirements

1. Use `ArrayList` for the book catalogue.
2. Use `LinkedHashSet` to remove duplicate book requests while preserving order.
3. Use `ArrayDeque` as the normal waitlist.
4. Use `PriorityQueue` for faculty-first requests.
5. Use `Iterator.remove()` to remove overdue books.
6. Compare `ArrayList` and `LinkedList` performance.

## Iteration Patterns

### for-each

Used for simple traversal.

```java
for (String book : books) {
    System.out.println(book);
}
```

### Iterator.remove()

Use `Iterator.remove()` when removing elements during iteration.

```java
Iterator<String> iterator = books.iterator();

while (iterator.hasNext()) {
    if (iterator.next().equals("Overdue Book")) {
        iterator.remove();
    }
}
```

Directly modifying a collection during a for-each loop can cause `ConcurrentModificationException`.

### ListIterator

`ListIterator` supports forward and backward traversal and allows modification of a list during iteration.

## Performance Comparison

Measure:

- Inserting elements
- Accessing elements using `get(i)`

Expected behavior:

- `ArrayList.get(i)` is fast.
- `LinkedList.get(i)` is slower because it traverses the list.
- LinkedList insertion is useful when inserting or removing elements through its linked structure.

## Project Application

Store project entities using suitable collections.

Examples:

- `List` for applications
- `Set` for unique documents
- `Queue` for pending applications

Implement FR1-FR3 in the console application.

## Acceptance Criteria

- Correct collection is selected for each requirement.
- Collection choice is justified in comments.
- Duplicate requests are removed.
- Faculty requests receive priority.
- Overdue items are removed safely.
- ArrayList and LinkedList timing is recorded.