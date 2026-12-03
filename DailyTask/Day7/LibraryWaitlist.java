import java.util.*;

public class LibraryWaitlist {

    public static void main(String[] args) {

        // ArrayList: ordered catalogue with fast get(index)
        List<String> catalogue = new ArrayList<>();
        catalogue.add("Java Programming");
        catalogue.add("Data Structures");
        catalogue.add("Database Systems");
        catalogue.add("Computer Networks");

        System.out.println("Catalogue:");
        for (String book : catalogue) {
            System.out.println(book);
        }

        // LinkedHashSet: removes duplicates and keeps insertion order
        Set<String> requests = new LinkedHashSet<>();
        requests.add("Java Programming");
        requests.add("Database Systems");
        requests.add("Java Programming");

        System.out.println("\nUnique Requests:");
        for (String book : requests) {
            System.out.println(book);
        }

        // ArrayDeque: normal FIFO waitlist
        Queue<String> waitlist = new ArrayDeque<>();
        waitlist.add("Student A");
        waitlist.add("Student B");
        waitlist.add("Student C");

        System.out.println("\nNormal Waitlist:");
        while (!waitlist.isEmpty()) {
            System.out.println(waitlist.poll());
        }

        // PriorityQueue: faculty receives higher priority
        PriorityQueue<String> priorityQueue =
                new PriorityQueue<>(Comparator.comparingInt(LibraryWaitlist::priority));

        priorityQueue.add("Student - Priority 2");
        priorityQueue.add("Faculty - Priority 1");
        priorityQueue.add("Student - Priority 2");

        System.out.println("\nPriority Waitlist:");
        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll());
        }

        // Iterator.remove(): safely remove overdue items
        List<String> overdue = new ArrayList<>();
        overdue.add("Book A");
        overdue.add("Overdue Book");
        overdue.add("Book B");

        Iterator<String> iterator = overdue.iterator();

        while (iterator.hasNext()) {
            if (iterator.next().equals("Overdue Book")) {
                iterator.remove();
            }
        }

        System.out.println("\nAfter Removing Overdue Items:");
        System.out.println(overdue);

        // ArrayList vs LinkedList timing
        int size = 100000;

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long start = System.nanoTime();
        arrayList.get(size / 2);
        long arrayTime = System.nanoTime() - start;

        start = System.nanoTime();
        linkedList.get(size / 2);
        long linkedTime = System.nanoTime() - start;

        System.out.println("\nTiming:");
        System.out.println("ArrayList get(i): " + arrayTime + " ns");
        System.out.println("LinkedList get(i): " + linkedTime + " ns");
    }

    static int priority(String request) {
        return request.startsWith("Faculty") ? 1 : 2;
    }
}