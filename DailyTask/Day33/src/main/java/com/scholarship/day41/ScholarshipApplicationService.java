package com.scholarship.day41;

public class ScholarshipApplicationService {
    private final ApplicationRepository applicationRepository;
    private final NotificationSender notificationSender;

    public ScholarshipApplicationService(
            ApplicationRepository applicationRepository,
            NotificationSender notificationSender) {
        this.applicationRepository = applicationRepository;
        this.notificationSender = notificationSender;
    }

    public Application submitApplication(Long studentId, Long schemeId) {
        if (applicationRepository.existsByStudentIdAndSchemeId(studentId, schemeId)) {
            throw new DuplicateApplicationException("Student has already applied for this scheme");
        }

        Application application = new Application(studentId, schemeId, "SUBMITTED");
        Application savedApplication = applicationRepository.save(application);
        notificationSender.sendApplicationSubmitted(studentId, schemeId);
        return savedApplication;
    }
}
