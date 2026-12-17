
package com.scholarship.scheme;

import jakarta.persistence.*;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "eligibility_rule")
public class EligibilityRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id")
    private Long ruleId;

 @JsonIgnore
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "scheme_id", nullable = false)
private Scheme scheme;

    @Column(name = "minimum_marks")
    private BigDecimal minimumMarks;

    @Column(name = "maximum_family_income")
    private BigDecimal maximumFamilyIncome;

    @Column(name = "eligible_course")
    private String eligibleCourse;

    @Column(name = "eligible_category")
    private String eligibleCategory;

    @Column(name = "minimum_age")
    private Integer minimumAge;

    @Column(name = "maximum_age")
    private Integer maximumAge;

    public EligibilityRule() {
    }

    public Long getRuleId() {
        return ruleId;
    }

    public void setRuleId(Long ruleId) {
        this.ruleId = ruleId;
    }

    public Scheme getScheme() {
        return scheme;
    }

    public void setScheme(Scheme scheme) {
        this.scheme = scheme;
    }

    public BigDecimal getMinimumMarks() {
        return minimumMarks;
    }

    public void setMinimumMarks(BigDecimal minimumMarks) {
        this.minimumMarks = minimumMarks;
    }

    public BigDecimal getMaximumFamilyIncome() {
        return maximumFamilyIncome;
    }

    public void setMaximumFamilyIncome(BigDecimal maximumFamilyIncome) {
        this.maximumFamilyIncome = maximumFamilyIncome;
    }

    public String getEligibleCourse() {
        return eligibleCourse;
    }

    public void setEligibleCourse(String eligibleCourse) {
        this.eligibleCourse = eligibleCourse;
    }

    public String getEligibleCategory() {
        return eligibleCategory;
    }

    public void setEligibleCategory(String eligibleCategory) {
        this.eligibleCategory = eligibleCategory;
    }

    public Integer getMinimumAge() {
        return minimumAge;
    }

    public void setMinimumAge(Integer minimumAge) {
        this.minimumAge = minimumAge;
    }

    public Integer getMaximumAge() {
        return maximumAge;
    }

    public void setMaximumAge(Integer maximumAge) {
        this.maximumAge = maximumAge;
    }
}
