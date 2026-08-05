package com.aion.recruitment.dto;
import com.aion.recruitment.domain.PaymentStatus; import jakarta.validation.constraints.*;
public record PaymentStatusUpdateRequest(@NotNull PaymentStatus status,@Size(max=100) String transactionReference) {}
