
package com.scholarship.auth;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final StudentService studentService;
    private final InstituteRepository instituteRepository;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            StudentService studentService,
            InstituteRepository instituteRepository) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.studentService = studentService;
        this.instituteRepository = instituteRepository;
    }

    @Transactional
    public User registerUser(RegistrationRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new DuplicateResourceException("Username already exists");
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already exists");
        }

        Institute institute = instituteRepository
                .findById(request.instituteId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Institute not found"));

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole("STUDENT");
        user.setIsActive(true);
        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        Student student = new Student();
        student.setUser(savedUser);
        student.setInstitute(institute);
        student.setFullName(request.fullName());
        student.setDateOfBirth(request.dateOfBirth());
        student.setGender(request.gender());
        student.setPhone(request.phone());
        student.setCourse(request.course());
        student.setAcademicYear(request.academicYear());
        student.setAnnualFamilyIncome(request.annualFamilyIncome());

        studentService.createStudent(student);

        return savedUser;
    }

    public User login(LoginRequest request) {

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())
                || !Boolean.TRUE.equals(user.getIsActive())) {
            throw new InvalidCredentialsException(
                    "Invalid username or password");
        }

        return user;
    }

    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public boolean usernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}
