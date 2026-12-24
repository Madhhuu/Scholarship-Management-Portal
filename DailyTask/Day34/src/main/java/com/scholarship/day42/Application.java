package com.scholarship.day42;

import jakarta.persistence.*;

@Entity
@Table(name = "scholarship_application")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long studentId;

    @Column(nullable = false)
    private Long schemeId;

    @Column(nullable = false)
    private String status;

    protected Application() {}

    public Application(Long studentId, Long schemeId, String status) {
        this.studentId = studentId;
        this.schemeId = schemeId;
        this.status = status;
    }

    public Long getId() { return id; }
    public Long getStudentId() { return studentId; }
    public Long getSchemeId() { return schemeId; }
    public String getStatus() { return status; }
}
