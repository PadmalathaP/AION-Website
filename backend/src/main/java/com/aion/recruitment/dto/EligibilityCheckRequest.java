package com.aion.recruitment.dto;
import com.aion.recruitment.domain.Category; import jakarta.validation.Valid; import jakarta.validation.constraints.*;
public record EligibilityCheckRequest(@NotNull @Valid ApplicantRequest applicant,@NotNull Category category,@NotNull @Positive Long programId) {}
