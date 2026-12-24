package com.scholarship.day41;

public class Application {
    private Long id;
    private Long studentId;
    private Long schemeId;
    private String status;

    public Application() {}

    public Application(Long studentId, Long schemeId, String status) {
        this.studentId = studentId;
        this.schemeId = schemeId;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getStudentId() { return studentId; }
    public Long getSchemeId() { return schemeId; }
    public String getStatus() { return status; }
}
