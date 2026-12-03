import java.util.*;

class Employee implements Comparable<Employee> {

    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Comparable: natural ordering by employee ID
    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }

    // equals and hashCode use the same field
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Employee)) return false;

        Employee other = (Employee) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + department + " - ₹" + salary;
    }
}

public class EmployeeDirectory {

    public static void main(String[] args) {

        // HashMap: fast employee lookup by ID
        Map<Integer, Employee> employees = new HashMap<>();

        employees.put(101, new Employee(101, "Arun", "IT", 60000));
        employees.put(102, new Employee(102, "Bala", "HR", 50000));
        employees.put(103, new Employee(103, "Cathy", "IT", 75000));
        employees.put(104, new Employee(104, "Divya", "Finance", 70000));
        employees.put(105, new Employee(105, "Esha", "IT", 75000));

        System.out.println("Employee Lookup:");
        System.out.println(employees.get(103));

        // Frequency count using merge()
        Map<String, Integer> departmentCount = new HashMap<>();

        for (Employee employee : employees.values()) {
            departmentCount.merge(
                    employee.getDepartment(),
                    1,
                    Integer::sum
            );
        }

        System.out.println("\nDepartment Frequency:");
        System.out.println(departmentCount);

        // TreeMap: sorted department report
        Map<String, Integer> sortedReport =
                new TreeMap<>(departmentCount);

        System.out.println("\nSorted Department Report:");
        for (Map.Entry<String, Integer> entry : sortedReport.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Comparable: sort by employee ID
        List<Employee> byId =
                new ArrayList<>(employees.values());

        Collections.sort(byId);

        System.out.println("\nEmployees by ID:");
        for (Employee employee : byId) {
            System.out.println(employee);
        }

        // Comparator 1: salary descending
        Comparator<Employee> bySalary =
                Comparator.comparing(Employee::getSalary)
                          .reversed()
                          .thenComparing(Employee::getName);

        byId.sort(bySalary);

        System.out.println("\nEmployees by Salary:");
        for (Employee employee : byId) {
            System.out.println(employee);
        }

        // Comparator 2: department, then name
        Comparator<Employee> byDepartment =
                Comparator.comparing(Employee::getDepartment)
                          .thenComparing(Employee::getName);

        byId.sort(byDepartment);

        System.out.println("\nEmployees by Department:");
        for (Employee employee : byId) {
            System.out.println(employee);
        }

        // Top 5 salary employees
        System.out.println("\nTop 5 Salary Employees:");

        byId.sort(bySalary);

        int limit = Math.min(5, byId.size());

        for (int i = 0; i < limit; i++) {
            System.out.println(byId.get(i));
        }

        // equals() and hashCode demonstration
        Employee e1 = new Employee(101, "Arun", "IT", 60000);
        Employee e2 = new Employee(101, "Another Name", "HR", 90000);

        System.out.println("\nEquals and HashCode:");
        System.out.println("e1 equals e2: " + e1.equals(e2));
        System.out.println("Same hashCode: " +
                (e1.hashCode() == e2.hashCode()));
    }
}