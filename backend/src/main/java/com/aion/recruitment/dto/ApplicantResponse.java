package com.aion.recruitment.dto;
import java.math.BigDecimal; import java.time.Instant;
public record ApplicantResponse(Long id,String name,String email,String phone,String qualification,BigDecimal percentage,Integer experienceMonths,String collegeName,String department,Instant createdAt) {}
