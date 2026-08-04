package com.aion.recruitment.dto;
import jakarta.validation.constraints.*;
public record PaymentFailureRequest(@NotBlank @Size(max=100) String orderId,@NotBlank @Size(max=500) String reason) {}
