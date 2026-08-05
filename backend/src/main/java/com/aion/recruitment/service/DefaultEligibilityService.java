package com.aion.recruitment.service;
import com.aion.recruitment.domain.Category; import com.aion.recruitment.dto.ApplicantRequest; import org.springframework.stereotype.Service;
@Service
public class DefaultEligibilityService implements EligibilityService {
 @Override public EligibilityDecision evaluate(ApplicantRequest applicant,Category requestedCategory){
  // TODO(Shyam/Business): Replace this pass-through after authoritative CAT_1-CAT_5 criteria are approved.
  return new EligibilityDecision(requestedCategory,com.aion.recruitment.domain.EligibilityStatus.PENDING_REVIEW,"Final CAT_1-CAT_5 thresholds are awaiting project-owner approval");
 }
}
