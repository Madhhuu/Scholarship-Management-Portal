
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

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 78));
        students.add(new Student(102, "Priya", 85));
        students.add(new Student(103, "Ravi", 62));

        System.out.println("Student Record Application");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}
