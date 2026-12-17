package com.scholarship.scheme;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EligibilityRuleService {

    private final EligibilityRuleRepository ruleRepository;
    private final SchemeRepository schemeRepository;

    public EligibilityRuleService(
            EligibilityRuleRepository ruleRepository,
            SchemeRepository schemeRepository) {
        this.ruleRepository = ruleRepository;
        this.schemeRepository = schemeRepository;
    }

    @Transactional
    public EligibilityRuleResponse createRule(
            Long schemeId,
            EligibilityRuleRequest request) {

        Scheme scheme = schemeRepository.findById(schemeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Scheme not found"));

        if (request.minimumAge() != null
                && request.maximumAge() != null
                && request.minimumAge() > request.maximumAge()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Minimum age cannot exceed maximum age");
        }

        EligibilityRule rule = new EligibilityRule();

        rule.setScheme(scheme);
        rule.setMinimumMarks(request.minimumMarks());
        rule.setMaximumFamilyIncome(request.maximumFamilyIncome());
        rule.setEligibleCourse(request.eligibleCourse());
        rule.setEligibleCategory(request.eligibleCategory());
        rule.setMinimumAge(request.minimumAge());
        rule.setMaximumAge(request.maximumAge());

        EligibilityRule saved = ruleRepository.save(rule);

        return new EligibilityRuleResponse(
                saved.getRuleId(),
                schemeId,
                saved.getMinimumMarks(),
                saved.getMaximumFamilyIncome(),
                saved.getEligibleCourse(),
                saved.getEligibleCategory(),
                saved.getMinimumAge(),
                saved.getMaximumAge()
        );
    }

    public List<EligibilityRule> getRules(Long schemeId) {
        if (!schemeRepository.existsById(schemeId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Scheme not found");
        }

        return ruleRepository.findByScheme_SchemeId(schemeId);
    }
}