package com.aion.recruitment.dto;
import com.aion.recruitment.domain.*;
public record ApplicationStatusResponse(String applicationNumber,ApplicationStatus applicationStatus,PaymentStatus paymentStatus) {}
