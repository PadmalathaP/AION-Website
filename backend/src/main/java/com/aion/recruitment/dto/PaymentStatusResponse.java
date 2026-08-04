package com.aion.recruitment.dto;
import com.aion.recruitment.domain.PaymentStatus; import java.time.Instant;
public record PaymentStatusResponse(String applicationNumber,PaymentStatus paymentStatus,java.math.BigDecimal amount,String orderId,String paymentId,String transactionReference,String failureReason,Instant updatedAt) {}
