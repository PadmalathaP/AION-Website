package com.aion.recruitment.service;
import com.aion.recruitment.domain.*;
public record EligibilityDecision(Category category,EligibilityStatus status,String message) {}
