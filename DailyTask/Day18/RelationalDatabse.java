import java.util.*;

public class RelationalDatabaseConcepts {
    record Student(int studentId, String studentName) {}
    record Faculty(int facultyId, String facultyName) {}
    record Course(int courseId, String courseName, int facultyId, double fee) {}
    record Registration(int studentId, int courseId) {}

    public static void main(String[] args) {
        System.out.println("DAY 18: RELATIONAL DATABASE CONCEPTS");
        System.out.println("====================================");

        System.out.println("\n1. FLAT COLLEGE_REGISTRATIONS DATA");
        System.out.println("Student | Course | Faculty | Fee");
        System.out.println("Anu     | Java   | Kumar   | 5000");
        System.out.println("Anu     | SQL    | Priya   | 4000");
        System.out.println("Bala    | Java   | Kumar   | 5000");
        System.out.println("Problem: student, course, faculty and fee details repeat.");

        List<Student> students = List.of(new Student(1, "Anu"), new Student(2, "Bala"));
        List<Faculty> faculties = List.of(new Faculty(10, "Kumar"), new Faculty(11, "Priya"));
        List<Course> courses = List.of(
            new Course(101, "Java", 10, 5000),
            new Course(102, "SQL", 11, 4000)
        );
        List<Registration> registrations = List.of(
            new Registration(1, 101),
            new Registration(1, 102),
            new Registration(2, 101)
        );

        System.out.println("\n2. NORMALIZED TABLES (3NF)");
        System.out.println("STUDENT(StudentID PK, StudentName)");
        students.forEach(s -> System.out.println(s.studentId() + " | " + s.studentName()));
        System.out.println("FACULTY(FacultyID PK, FacultyName)");
        faculties.forEach(f -> System.out.println(f.facultyId() + " | " + f.facultyName()));
        System.out.println("COURSE(CourseID PK, CourseName, FacultyID FK, Fee)");
        courses.forEach(c -> System.out.println(c.courseId() + " | " + c.courseName()
            + " | Faculty " + c.facultyId() + " | " + c.fee()));
        System.out.println("REGISTRATION(StudentID PK/FK, CourseID PK/FK)");
        registrations.forEach(r -> System.out.println(r.studentId() + " | " + r.courseId()));

        System.out.println("\n3. KEYS AND RELATIONSHIPS");
        System.out.println("Primary key: uniquely identifies each row.");
        System.out.println("Candidate key: minimal column set that can identify each row.");
        System.out.println("Foreign key: references a key in another table.");
        System.out.println("Student to Registration: 1:N");
        System.out.println("Course to Registration: 1:N");
        System.out.println("Student to Course: M:N, resolved using REGISTRATION.");
        System.out.println("1:1 example: one person has one passport record.");

        System.out.println("\n4. NORMALIZATION: 1NF -> 2NF -> 3NF");
        System.out.println("1NF: each cell contains one atomic value; remove repeating groups.");
        System.out.println("2NF: in 1NF, and every non-key attribute depends on the whole candidate key.");
        System.out.println("3NF: in 2NF, and no non-key attribute depends transitively on a key.");
        System.out.println("Update anomaly: repeated faculty data must be updated in many rows.");
        System.out.println("Insert anomaly: course details cannot be stored independently.");
        System.out.println("Delete anomaly: deleting a registration might remove the only course details.");

        System.out.println("\n5. SCHOLARSHIP MANAGEMENT PORTAL ER DESIGN");
        System.out.println("STUDENT 1 ----- N APPLICATION");
        System.out.println("SCHEME 1 ------- N APPLICATION");
        System.out.println("INSTITUTE 1 ---- N APPLICATION");
        System.out.println("APPLICATION 1 -- N DOCUMENT");
        System.out.println("APPLICATION 1 -- N VERIFICATION");
        System.out.println("APPLICATION 1 -- 0..1 DISBURSEMENT");
        System.out.println("STUDENT(StudentID PK, Name, Email UNIQUE)");
        System.out.println("INSTITUTE(InstituteID PK, InstituteName)");
        System.out.println("SCHEME(SchemeID PK, SchemeName)");
        System.out.println("APPLICATION(ApplicationID PK, StudentID FK, SchemeID FK, InstituteID FK, Status)");
        System.out.println("DOCUMENT(DocumentID PK, ApplicationID FK, DocumentType)");
        System.out.println("VERIFICATION(VerificationID PK, ApplicationID FK, VerifierName, Result)");
        System.out.println("DISBURSEMENT(DisbursementID PK, ApplicationID FK UNIQUE, Amount)");

        System.out.println("\n6. RDBMS VS NOSQL");
        System.out.println("RDBMS: structured data, fixed schema, joins and strong relationships.");
        System.out.println("Examples: banking, student records, scholarship applications.");
        System.out.println("NoSQL: flexible schema and document/key-value/graph data models.");
        System.out.println("Examples: varied product catalogs, event logs and caching.");
        System.out.println("\nEND OF DAY 18 DEMONSTRATION");
    }
}