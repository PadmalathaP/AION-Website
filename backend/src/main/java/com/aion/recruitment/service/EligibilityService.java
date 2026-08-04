package com.aion.recruitment.service;
import com.aion.recruitment.domain.Category; import com.aion.recruitment.dto.ApplicantRequest;
public interface EligibilityService { EligibilityDecision evaluate(ApplicantRequest applicant, Category requestedCategory); }
