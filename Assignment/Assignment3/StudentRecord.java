
import java.util.ArrayList;
import java.util.List;

public class StudentRecord {

    static class Student {
        int id;
        String name;
        double marks;

        Student(int id, String name, double marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return id + " - " + name + " - " + marks;
        }
    }

    // Method to search student by ID
    static Student findStudent(List<Student> students, int id) {
        for (Student student : students) {
            if (student.id == id) {
                return student;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 78));
        students.add(new Student(102, "Priya", 85));
        students.add(new Student(103, "Ravi", 62));

        System.out.println("Student Record Application");

        // Display all students
        for (Student student : students) {
            System.out.println(student);
        }

        // Search student by ID
        System.out.println("\nSearch Result:");

        Student result = findStudent(students, 102);

        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Student not found");
        }
    }
}
