
package com.scholarship.scheme;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class SchemeService {

    private final SchemeRepository schemeRepository;
    private final EligibilityRuleRepository eligibilityRuleRepository;

    public SchemeService(
            SchemeRepository schemeRepository,
            EligibilityRuleRepository eligibilityRuleRepository) {

        this.schemeRepository = schemeRepository;
        this.eligibilityRuleRepository = eligibilityRuleRepository;
    }

    private SchemeResponse convertToResponse(Scheme scheme) {
        return new SchemeResponse(
                scheme.getSchemeId(),
                scheme.getSchemeName(),
                scheme.getDescription(),
                scheme.getScholarshipAmount(),
                scheme.getStartDate(),
                scheme.getDeadline(),
                scheme.getAcademicYear(),
                scheme.getStatus(),
                scheme.getCreatedAt()
        );
    }

    // Create a new scholarship scheme
    @Transactional
    public SchemeResponse createScheme(SchemeRequest request) {

        Scheme scheme = new Scheme();

        scheme.setSchemeName(request.schemeName());
        scheme.setDescription(request.description());
        scheme.setScholarshipAmount(request.scholarshipAmount());
        scheme.setStartDate(request.startDate());
        scheme.setDeadline(request.deadline());
        scheme.setAcademicYear(request.academicYear());
        scheme.setStatus(request.status());
        scheme.setCreatedAt(LocalDateTime.now());

        Scheme savedScheme = schemeRepository.save(scheme);

        return convertToResponse(savedScheme);
    }

    // Get all schemes with pagination
    public Page<SchemeResponse> getAllSchemes(Pageable pageable) {
        return schemeRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    // Get one scheme by ID
    public Optional<SchemeResponse> getSchemeById(Long schemeId) {
        return schemeRepository.findById(schemeId)
                .map(this::convertToResponse);
    }

    // Get eligibility rules for a scheme
    public List<EligibilityRule> getEligibilityRules(Long schemeId) {
        return eligibilityRuleRepository
                .findByScheme_SchemeId(schemeId);
    }

    // Check whether a scheme exists
    public boolean schemeExists(Long schemeId) {
        return schemeRepository.existsById(schemeId);
    }
}
