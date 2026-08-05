package com.aion.recruitment.dto;
import com.aion.recruitment.domain.Category; import jakarta.validation.Valid; import jakarta.validation.constraints.*;
public record ApplicationUpdateRequest(@Valid ApplicantRequest applicant, Category category, @Positive Long programId) {}
