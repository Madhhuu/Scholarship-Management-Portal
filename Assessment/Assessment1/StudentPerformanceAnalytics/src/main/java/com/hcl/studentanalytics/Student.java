package com.hcl.studentanalytics;

public class Student {
    private final int studentId;
    private final String studentName;
    private final String department;
    private final int semester;
    private final double subject1;
    private final double subject2;
    private final double subject3;

    public Student(int studentId, String studentName, String department,
                   int semester, double subject1, double subject2, double subject3) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    public double getTotalMarks() {
        return subject1 + subject2 + subject3;
    }

    public double getPercentage() {
        return getTotalMarks() / 3.0;
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %d | Name: %s | Department: %s | Semester: %d | Total: %.0f/300 | Percentage: %.2f%%",
            studentId, studentName, department, semester,
            getTotalMarks(), getPercentage()
        );
    }
}
