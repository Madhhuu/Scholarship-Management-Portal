package com.assessment.student.service;

import com.assessment.student.model.Student;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Generates synchronous and asynchronous department-wise performance reports.
 */
public class ReportService {

    public String generateDepartmentReport(List<Student> students) {
        List<Student> snapshot = List.copyOf(students);
        if (snapshot.isEmpty()) {
            return "No student records available to generate report.";
        }

        Map<String, List<Student>> byDept = snapshot.stream()
                .collect(Collectors.groupingBy(Student::department));

        StringBuilder sb = new StringBuilder();
        sb.append("\n=== DEPARTMENT PERFORMANCE REPORT ===\n");
        sb.append(String.format("%-10s %-10s %-14s %-15s%n",
                "Dept", "Students", "Avg %", "Topper"));
        sb.append("-".repeat(52)).append("\n");

        byDept.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    String dept = entry.getKey();
                    List<Student> deptStudents = entry.getValue();
                    double avgPct = deptStudents.stream()
                            .mapToDouble(Student::percentage)
                            .average()
                            .orElse(0.0);
                    String topperName = deptStudents.stream()
                            .max(Comparator.comparingDouble(Student::totalMarks))
                            .map(s -> s.studentName() + " (" + String.format("%.1f%%", s.percentage()) + ")")
                            .orElse("N/A");

                    sb.append(String.format("%-10s %-10d %-14.2f %-15s%n",
                            dept, deptStudents.size(), avgPct, topperName));
                });

        return sb.toString();
    }

    public CompletableFuture<String> generateDepartmentReportAsync(List<Student> students) {
        List<Student> snapshot = List.copyOf(students);
        return CompletableFuture.supplyAsync(() -> generateDepartmentReport(snapshot));
    }
}
