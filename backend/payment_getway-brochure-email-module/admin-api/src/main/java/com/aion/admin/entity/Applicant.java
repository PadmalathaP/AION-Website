package com.aion.admin.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "applicants")
public class Applicant {

    public enum Category { CAT_1, CAT_2, CAT_3, CAT_4, CAT_5 }
    public enum PaymentStatus { PENDING, SUCCESS, FAILED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(nullable = false, length = 150)
    private String email;

    @Column(nullable = false, length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column(name = "terms_accepted")
    private Boolean termsAccepted;

    @Column(name = "application_fee")
    private BigDecimal applicationFee;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status")
    private PaymentStatus paymentStatus;

    @Column(name = "payment_ref_id", length = 100)
    private String paymentRefId;

    @Column(name = "submitted_at", insertable = false, updatable = false)
    private LocalDateTime submittedAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Category getCategory() { return category; }
    public Boolean getTermsAccepted() { return termsAccepted; }
    public BigDecimal getApplicationFee() { return applicationFee; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public String getPaymentRefId() { return paymentRefId; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}