package com.aion.recruitment.dto;
import com.aion.recruitment.domain.*; import java.time.Instant;
public record ApplicationResponse(Long id,String applicationNumber,ApplicantResponse applicant,ReferenceResponse program,Category category,EligibilityStatus eligibilityStatus,ApplicationStatus applicationStatus,PaymentStatus paymentStatus,java.math.BigDecimal applicationFee,Instant createdAt,Instant updatedAt) {}
