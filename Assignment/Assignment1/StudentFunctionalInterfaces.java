
import java.util.*;
import java.util.function.*;

record Student(int studentId, String name, int marks) {}

public class StudentFunctionalInterfaces {

    public static void main(String[] args) {

        // Store 10 students in a collection
        List<Student> students = List.of(
            new Student(101, "Arun", 85),
            new Student(102, "Priya", 42),
            new Student(103, "Kumar", 76),
            new Student(104, "Divya", 91),
            new Student(105, "Rahul", 58),
            new Student(106, "Meena", 33),
            new Student(107, "Vijay", 67),
            new Student(108, "Anu", 49),
            new Student(109, "Karthik", 88),
            new Student(110, "Nila", 72)
        );

        // Predicate: checks whether marks are 50 or above
        Predicate<Student> passed =
            student -> student.marks() >= 50;

        // Function: converts student details into a String
        Function<Student, String> displayStudent =
            student -> "ID: " + student.studentId()
                + " | Name: " + student.name()
                + " | Marks: " + student.marks();

        // Consumer: prints the result
        Consumer<String> printer = System.out::println;

        System.out.println("===== STUDENT DETAILS =====");
        students.forEach(student ->
            System.out.println(displayStudent.apply(student))
        );

        System.out.println("\n===== PASSED STUDENTS =====");

        students.stream()
            .filter(passed)
            .map(displayStudent)
            .forEach(printer);

        System.out.println("\nTotal Students: " + students.size());
    }
}
