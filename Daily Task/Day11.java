
import java.util.*;

class Student {
    private int id;
    private String name;
    private String email;

    public Student(int id, String name, String email) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid student ID");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}

class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        for (Student s : students) {
            if (s.getId() == student.getId()) {
                throw new IllegalArgumentException("Duplicate student ID");
            }
        }

        students.add(student);
        System.out.println("Student added successfully.");
    }

    public Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public void displayStudents() {
        for (Student student : students) {
            student.display();
            System.out.println();
        }
    }
}

public class PromptReviewDrill {
    public static void main(String[] args) {

        StudentService service = new StudentService();

        try {
            service.addStudent(
                new Student(101, "Arun", "arun@gmail.com")
            );

            service.addStudent(
                new Student(102, "Priya", "priya@gmail.com")
            );

            System.out.println("\n--- STUDENT DIRECTORY ---");
            service.displayStudents();

            System.out.println("--- SEARCH ---");
            Student result = service.findStudent(101);

            if (result != null) {
                result.display();
            } else {
                System.out.println("Student not found");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
