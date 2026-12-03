import java.util.*;

class ApplicationException extends Exception {
    public ApplicationException(String message) {
        super(message);
    }
}

class Student {
    private final int id;
    private final String name;

    public Student(int id, String name) {
        if (id <= 0 || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid student details");
        }

        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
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
        return id + " - " + name;
    }
}

class Scheme {
    private final int id;
    private final String name;

    public Scheme(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}

class Application {
    private final int id;
    private final Student student;
    private final Scheme scheme;
    private String status;

    public Application(int id, Student student, Scheme scheme) {
        this.id = id;
        this.student = student;
        this.scheme = scheme;
        this.status = "SUBMITTED";
    }

    public int getId() {
        return id;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Application ID: " + id
                + "\nStudent: " + student
                + "\nScheme: " + scheme
                + "\nStatus: " + status;
    }
}

class InMemoryRepository<T> {

    private final Map<Integer, T> data = new HashMap<>();

    public void save(int id, T value) {
        data.put(id, value);
    }

    public T findById(int id) {
        return data.get(id);
    }

    public Collection<T> findAll() {
        return List.copyOf(data.values());
    }
}

public class CoreJavaAssessment {

    static Scanner scanner = new Scanner(System.in);

    static InMemoryRepository<Student> students =
            new InMemoryRepository<>();

    static InMemoryRepository<Scheme> schemes =
            new InMemoryRepository<>();

    static InMemoryRepository<Application> applications =
            new InMemoryRepository<>();

    static int nextApplicationId = 1;

    public static void main(String[] args) {

        loadData();

        while (true) {

            System.out.println("\n=== Scholarship Management Portal ===");
            System.out.println("1. Apply for Scholarship");
            System.out.println("2. Verify Application");
            System.out.println("3. View Applications");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        applyForScholarship();
                        break;

                    case 2:
                        verifyApplication();
                        break;

                    case 3:
                        viewApplications();
                        break;

                    case 4:
                        System.out.println("Application closed.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (ApplicationException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void loadData() {

        schemes.save(1, new Scheme(1, "Merit Scholarship"));
        schemes.save(2, new Scheme(2, "Engineering Scholarship"));

        students.save(101, new Student(101, "Arun"));
        students.save(102, new Student(102, "Divya"));
    }

    static void applyForScholarship()
            throws ApplicationException {

        System.out.print("Enter Student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        Student student = students.findById(studentId);

        if (student == null) {
            throw new ApplicationException("Student not found.");
        }

        System.out.println("Available Schemes:");

        for (Scheme scheme : schemes.findAll()) {
            System.out.println(scheme);
        }

        System.out.print("Enter Scheme ID: ");
        int schemeId = Integer.parseInt(scanner.nextLine());

        Scheme scheme = schemes.findById(schemeId);

        if (scheme == null) {
            throw new ApplicationException("Scheme not found.");
        }

        Application application =
                new Application(nextApplicationId++, student, scheme);

        applications.save(application.getId(), application);

        System.out.println("Application submitted successfully.");
        System.out.println(application);
    }

    static void verifyApplication()
            throws ApplicationException {

        System.out.print("Enter Application ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        Application application = applications.findById(id);

        if (application == null) {
            throw new ApplicationException("Application not found.");
        }

        System.out.println(application);

        System.out.print("Approve application? (Y/N): ");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("Y")) {
            application.updateStatus("VERIFIED");
        } else {
            application.updateStatus("REJECTED");
        }

        System.out.println("Application status updated.");
        System.out.println(application);
    }

    static void viewApplications() {

        System.out.println("\nApplications:");

        for (Application application : applications.findAll()) {
            System.out.println(application);
            System.out.println();
        }
    }
}