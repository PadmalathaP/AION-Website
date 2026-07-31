package com.aion.recruitment.dto;
import com.aion.recruitment.domain.*; import java.time.Instant;
public record ApplicationResponse(String applicationNumber,ApplicantResponse applicant,ReferenceResponse program,Category category,ApplicationStatus applicationStatus,PaymentStatus paymentStatus,Instant createdAt,Instant updatedAt) {}
