
import java.util.*;

class StudentRecord {
    int id;
    String name;
    double cgpa;

    StudentRecord(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }
}

class ScholarshipRecord {
    int id;
    String name;
    double minimumCGPA;
    double amount;

    ScholarshipRecord(int id, String name,
                      double minimumCGPA, double amount) {
        this.id = id;
        this.name = name;
        this.minimumCGPA = minimumCGPA;
        this.amount = amount;
    }
}

class ApplicationRecord {
    int studentId;
    int scholarshipId;
    String status;

    ApplicationRecord(int studentId, int scholarshipId) {
        this.studentId = studentId;
        this.scholarshipId = scholarshipId;
        this.status = "SUBMITTED";
    }
}

public class ScholarshipConsoleApp {

    static Scanner sc = new Scanner(System.in);

    static List<StudentRecord> students = new ArrayList<>();
    static List<ScholarshipRecord> scholarships = new ArrayList<>();
    static List<ApplicationRecord> applications = new ArrayList<>();

    static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        if (id <= 0 || cgpa < 0 || cgpa > 10) {
            System.out.println("Invalid student details.");
            return;
        }

        students.add(new StudentRecord(id, name, cgpa));
        System.out.println("Student registered successfully.");
    }

    static void viewScholarships() {
        System.out.println("\nAvailable Scholarships:");

        for (ScholarshipRecord s : scholarships) {
            System.out.println(
                s.id + " - " + s.name +
                " | Minimum CGPA: " + s.minimumCGPA +
                " | Amount: Rs." + s.amount
            );
        }
    }

    static void applyScholarship() {
        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter scholarship ID: ");
        int scholarshipId = sc.nextInt();

        StudentRecord student = null;
        ScholarshipRecord scholarship = null;

        for (StudentRecord s : students) {
            if (s.id == studentId) {
                student = s;
                break;
            }
        }

        for (ScholarshipRecord s : scholarships) {
            if (s.id == scholarshipId) {
                scholarship = s;
                break;
            }
        }

        if (student == null || scholarship == null) {
            System.out.println("Student or scholarship not found.");
            return;
        }

        for (ApplicationRecord a : applications) {
            if (a.studentId == studentId &&
                a.scholarshipId == scholarshipId) {
                System.out.println("Application already exists.");
                return;
            }
        }

        if (student.cgpa < scholarship.minimumCGPA) {
            System.out.println("Student is not eligible.");
            return;
        }

        applications.add(
            new ApplicationRecord(studentId, scholarshipId)
        );

        System.out.println("Application submitted successfully.");
    }

    static void viewApplications() {
        System.out.println("\nApplication Details:");

        for (ApplicationRecord a : applications) {
            System.out.println(
                "Student ID: " + a.studentId +
                " | Scholarship ID: " + a.scholarshipId +
                " | Status: " + a.status
            );
        }
    }

    public static void main(String[] args) {

        scholarships.add(
            new ScholarshipRecord(1, "Merit Scholarship", 8.0, 50000)
        );

        int choice;

        do {
            System.out.println("\n===== SCHOLARSHIP PORTAL =====");
            System.out.println("1. Register Student");
            System.out.println("2. View Scholarships");
            System.out.println("3. Apply for Scholarship");
            System.out.println("4. View Applications");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewScholarships();
                    break;
                case 3:
                    applyScholarship();
                    break;
                case 4:
                    viewApplications();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
