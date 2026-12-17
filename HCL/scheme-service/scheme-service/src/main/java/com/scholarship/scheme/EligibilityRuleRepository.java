package com.scholarship.scheme;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EligibilityRuleRepository
        extends JpaRepository<EligibilityRule, Long> {

    List<EligibilityRule> findByScheme_SchemeId(Long schemeId);
}