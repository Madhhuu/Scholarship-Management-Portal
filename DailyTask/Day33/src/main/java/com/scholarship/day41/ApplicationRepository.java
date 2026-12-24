package com.scholarship.day41;

import java.util.Optional;

public interface ApplicationRepository {
    boolean existsByStudentIdAndSchemeId(Long studentId, Long schemeId);
    Application save(Application application);
    Optional<Application> findById(Long applicationId);
}
