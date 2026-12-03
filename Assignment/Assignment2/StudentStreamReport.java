
import java.util.*;
import java.util.stream.*;

record Student(int studentId, String name, int marks) {}

public class StudentStreamReport {

    public static void main(String[] args) {

        // Store 10 students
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

        System.out.println("===== STUDENT STATISTICS =====");

        // Count passed students
        long passedCount = students.stream()
            .filter(student -> student.marks() >= 50)
            .count();

        // Find highest mark
        OptionalInt highestMark = students.stream()
            .mapToInt(Student::marks)
            .max();

        // Calculate average mark
        double averageMark = students.stream()
            .mapToInt(Student::marks)
            .average()
            .orElse(0.0);

        System.out.println("Total Students: " + students.size());
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Highest Mark: " + highestMark.orElse(0));
        System.out.printf("Average Mark: %.2f%n", averageMark);


        // Optional: Search for a student
        System.out.println("\n===== STUDENT SEARCH =====");

        int searchId = 105;

        Optional<Student> result = students.stream()
            .filter(student -> student.studentId() == searchId)
            .findFirst();

        result.ifPresentOrElse(
            student -> System.out.println(
                "Student Found: " + student.name()
                + " | Marks: " + student.marks()
            ),
            () -> System.out.println("Student Not Found")
        );


        // Switch expression: Convert marks into grades
        System.out.println("\n===== STUDENT GRADES =====");

        for (Student student : students) {

            String grade = switch (student.marks() / 10) {
                case 10, 9 -> "A";
                case 8 -> "B";
                case 7 -> "C";
                case 6 -> "D";
                case 5 -> "E";
                default -> "F";
            };

            System.out.println(
                student.name() + " - " + grade
            );
        }


        // Text block: Generate formatted report
        String report = """
                ====================================
                       STUDENT PERFORMANCE REPORT
                ====================================
                Total Students   : %d
                Passed Students  : %d
                Failed Students  : %d
                Highest Mark     : %d
                Average Mark     : %.2f
                Passing Mark     : 50
                ====================================
                """.formatted(
                    students.size(),
                    passedCount,
                    students.size() - passedCount,
                    highestMark.orElse(0),
                    averageMark
                );

        System.out.println("\n" + report);
    }
}
