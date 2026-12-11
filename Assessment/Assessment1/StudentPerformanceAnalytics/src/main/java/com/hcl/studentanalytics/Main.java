package com.hcl.studentanalytics;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {

        // 1. Add 10 student records. The list is unmodifiable.
        List<Student> students = Collections.unmodifiableList(Arrays.asList(
            new Student(101, "Arun",   "ECE", 5, 88, 91, 84),
            new Student(102, "Bala",   "CSE", 5, 76, 82, 79),
            new Student(103, "Charan", "EEE", 5, 69, 74, 72),
            new Student(104, "Divya",  "ECE", 5, 95, 92, 97),
            new Student(105, "Ezhil",  "CSE", 5, 85, 89, 90),
            new Student(106, "Farah",  "IT",  5, 72, 78, 75),
            new Student(107, "Gokul",  "EEE", 5, 81, 80, 86),
            new Student(108, "Harini", "ECE", 5, 79, 84, 88),
            new Student(109, "Irfan",  "IT",  5, 91, 87, 89),
            new Student(110, "Janani", "CSE", 5, 68, 73, 70)
        ));

        // 2. Display all students.
        System.out.println("===== ALL STUDENTS =====");
        students.forEach(System.out::println);

        // 3. Filter students scoring above 75% using Predicate and Streams.
        Predicate<Student> above75 = s -> s.getPercentage() > 75;
        System.out.println("\n===== STUDENTS ABOVE 75% =====");
        students.stream().filter(above75).forEach(System.out::println);

        // 4. Calculate average marks using mapToDouble() and average().
        double average = students.stream()
                .mapToDouble(Student::getTotalMarks)
                .average().orElse(0.0);
        System.out.printf("\nClass Average: %.2f / 300 (%.2f%%)%n", average, average / 3);

        // 5. Find the topper using Optional and Comparator.
        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::getTotalMarks));
        System.out.println("\n===== TOPPER =====");
        if (topper.isPresent()) {
            System.out.println(topper.get());
        } else {
            System.out.println("No student records found.");
        }

        // 6. Sort students by total marks in descending order.
        System.out.println("\n===== SORTED STUDENTS =====");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getTotalMarks).reversed())
                .forEach(System.out::println);

        // 7. Group students by department.
        Map<String, List<Student>> groups = students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment));
        System.out.println("\n===== DEPARTMENT-WISE STUDENTS =====");
        groups.forEach((department, list) -> {
            System.out.println(department + ":");
            list.forEach(System.out::println);
        });

        // 8. Optional search for a student who may not exist.
        int searchId = 999;
        Optional<Student> result = students.stream()
                .filter(s -> s.getStudentId() == searchId)
                .findFirst();
        System.out.println("\n===== OPTIONAL SEARCH =====");
        System.out.println(result.isPresent()
                ? result.get()
                : "Student ID " + searchId + " not found.");

        // 9. Department-wise performance report.
        System.out.println("\n===== DEPARTMENT PERFORMANCE =====");
        groups.forEach((department, list) -> {
            double deptAverage = list.stream()
                    .mapToDouble(Student::getPercentage)
                    .average().orElse(0.0);
            System.out.printf("%s | Students: %d | Average: %.2f%%%n",
                    department, list.size(), deptAverage);
        });

        // 10. Generate the report asynchronously using CompletableFuture.
        CompletableFuture<String> futureReport = CompletableFuture.supplyAsync(() -> {
            return students.stream()
                    .collect(Collectors.groupingBy(
                            Student::getDepartment,
                            Collectors.averagingDouble(Student::getPercentage)))
                    .entrySet().stream()
                    .map(e -> e.getKey() + " average = "
                            + String.format("%.2f%%", e.getValue()))
                    .collect(Collectors.joining("\n"));
        });

        System.out.println("\n===== ASYNC PERFORMANCE REPORT =====");
        System.out.println(futureReport.get());
    }
}
