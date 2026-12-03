import java.util.*;

class Student {

    private final int id;
    private final String name;
    private final List<String> courses;

    public Student(int id, String name) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Return a copy to protect internal collection
    public List<String> getCourses() {
        return List.copyOf(courses);
    }

    public void addCourse(String course) {

        if (course == null || course.isBlank()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }

        courses.add(course);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + courses;
    }
}

public class StudentService {

    private final Map<Integer, Student> students = new HashMap<>();

    public void addStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        students.put(student.getId(), student);
    }

    public Student findStudent(int id) {
        return students.get(id);
    }

    public List<Student> getAllStudents() {
        return List.copyOf(students.values());
    }

    public void printStudents() {
        for (Student student : students.values()) {
            System.out.println(student);
        }
    }

    public static void main(String[] args) {

        StudentService service = new StudentService();

        Student s1 = new Student(101, "Arun");
        s1.addCourse("Java");
        s1.addCourse("SQL");

        Student s2 = new Student(102, "Divya");
        s2.addCourse("Python");

        service.addStudent(s1);
        service.addStudent(s2);

        System.out.println("All Students:");
        service.printStudents();

        System.out.println("\nFind Student 101:");
        System.out.println(service.findStudent(101));

        System.out.println("\nSafe Course List:");
        System.out.println(s1.getCourses());
    }
}