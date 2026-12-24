package com.scholarship.day42;

import org.springframework.stereotype.Service;

@Service
public class ApplicationService {
    private final ApplicationRepository repository;

    public ApplicationService(ApplicationRepository repository) {
        this.repository = repository;
    }

    public ApplicationResponse create(CreateApplicationRequest request) {
        Application application = new Application(
                request.studentId(), request.schemeId(), "SUBMITTED");
        return ApplicationResponse.from(repository.save(application));
    }

    public ApplicationResponse getById(Long id) {
        Application application = repository.findById(id)
                .orElseThrow(() -> new ApplicationNotFoundException(id));
        return ApplicationResponse.from(application);
    }
}
