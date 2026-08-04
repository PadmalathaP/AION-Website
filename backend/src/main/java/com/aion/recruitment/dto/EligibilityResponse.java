package com.aion.recruitment.dto;
import com.aion.recruitment.domain.*;
public record EligibilityResponse(Category category,EligibilityStatus status,String message) {}
