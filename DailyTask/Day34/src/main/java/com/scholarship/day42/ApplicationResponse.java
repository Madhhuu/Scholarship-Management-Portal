package com.scholarship.day42;

public record ApplicationResponse(Long id, Long studentId, Long schemeId, String status) {
    public static ApplicationResponse from(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getStudentId(),
                application.getSchemeId(),
                application.getStatus()
        );
    }
}
