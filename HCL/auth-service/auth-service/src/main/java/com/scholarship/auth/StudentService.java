package com.scholarship.auth;

import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Dependency Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Create student profile
    public Student createStudent(Student student) {

        if (studentRepository.existsByUser_UserId(
                student.getUser().getUserId())) {

            throw new RuntimeException(
                    "Student profile already exists for this user"
            );
        }

        return studentRepository.save(student);
    }

    // Find student using user ID
    public Optional<Student> getStudentByUserId(Long userId) {

        return studentRepository.findByUser_UserId(userId);
    }
}