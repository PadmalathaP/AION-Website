package com.aion.recruitment.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal;
public record ApplicantRequest(
 @NotBlank @Size(max=120) @Pattern(regexp="^[\\p{L}][\\p{L} .'-]*$",message="must contain a valid name") String name,
 @NotBlank @Email @Size(max=254) String email,
 @NotBlank @Pattern(regexp="^\\+?[0-9]{10,15}$",message="must contain 10 to 15 digits and may start with +") String phone,
 @NotBlank @Size(max=150) String qualification,
 @NotNull @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal percentage,
 @NotNull @Min(0) @Max(720) Integer experienceMonths,
 @Size(max=150) String collegeName, @Size(max=100) String department,
 com.aion.recruitment.domain.Category category) {}
