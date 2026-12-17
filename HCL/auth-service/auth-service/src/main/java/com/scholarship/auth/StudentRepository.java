package com.scholarship.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByUser_UserId(Long userId);

    Optional<Student> findByUser_UserId(Long userId);
}