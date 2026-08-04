package com.aion.recruitment.dto;
import java.math.BigDecimal;
public record PaymentOrderResponse(String applicationNumber,String orderId,BigDecimal amount,String currency) {}
