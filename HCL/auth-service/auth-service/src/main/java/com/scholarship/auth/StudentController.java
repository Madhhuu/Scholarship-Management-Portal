package com.scholarship.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor Dependency Injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Get student profile using user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<StudentResponse> getStudentByUserId(
            @PathVariable Long userId) {

        return studentService.getStudentByUserId(userId)
                .map(student -> new StudentResponse(
                        student.getStudentId(),
                        student.getUser().getUserId(),
                        student.getFullName(),
                        student.getDateOfBirth(),
                        student.getGender(),
                        student.getPhone(),
                        student.getCourse(),
                        student.getAcademicYear(),
                        student.getAnnualFamilyIncome()
                ))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}