package com.aion.recruitment.dto;
import com.aion.recruitment.domain.Category; import jakarta.validation.Valid; import jakarta.validation.constraints.*;
public record ApplicationSubmitRequest(@NotNull @Valid ApplicantRequest applicant,@NotNull Category category,@NotNull @Positive Long programId,@AssertTrue(message="must be accepted") boolean termsAccepted) {}
