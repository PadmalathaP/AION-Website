package com.aion.recruitment.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="applicants", uniqueConstraints=@UniqueConstraint(name="uk_applicant_email", columnNames="email"))
public class Applicant {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="full_name", nullable=false, length=150) private String name;
    @Column(nullable=false, length=254) private String email;
    @Column(nullable=false, length=20) private String phone;
    @Column(nullable=false, length=150) private String qualification;
    @Column(nullable=false, precision=5, scale=2) private java.math.BigDecimal percentage;
    @Column(nullable=false) private Integer experienceMonths;
    @Column(length=150) private String collegeName;
    @Column(length=100) private String department;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=10) private Category category;
    @Column(name="terms_accepted") private Boolean termsAccepted;
    @Column(name="application_fee",precision=10,scale=2) private java.math.BigDecimal applicationFee;
    @Column(name="payment_status",length=20) private String paymentStatus;
    @Column(name="payment_ref_id",length=100) private String paymentRefId;
    @Column(name="submitted_at",nullable=false, updatable=false) private Instant createdAt;
    @Column(name="updated_at",nullable=false) private Instant updatedAt;
    @PrePersist void create(){ createdAt=updatedAt=Instant.now(); }
    @PreUpdate void update(){ updatedAt=Instant.now(); }
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getQualification(){return qualification;} public void setQualification(String v){qualification=v;}
    public java.math.BigDecimal getPercentage(){return percentage;} public void setPercentage(java.math.BigDecimal v){percentage=v;}
    public Integer getExperienceMonths(){return experienceMonths;} public void setExperienceMonths(Integer v){experienceMonths=v;}
    public String getCollegeName(){return collegeName;} public void setCollegeName(String v){collegeName=v;} public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public Category getCategory(){return category;} public void setCategory(Category v){category=v;} public Boolean getTermsAccepted(){return termsAccepted;} public void setTermsAccepted(Boolean v){termsAccepted=v;} public java.math.BigDecimal getApplicationFee(){return applicationFee;} public void setApplicationFee(java.math.BigDecimal v){applicationFee=v;} public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;} public String getPaymentRefId(){return paymentRefId;} public void setPaymentRefId(String v){paymentRefId=v;}
    public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
}
