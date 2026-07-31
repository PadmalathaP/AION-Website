package com.aion.recruitment.dto;
import com.aion.recruitment.domain.PaymentStatus; import java.time.Instant;
public record PaymentStatusResponse(String applicationNumber,PaymentStatus paymentStatus,String transactionReference,Instant updatedAt) {}
