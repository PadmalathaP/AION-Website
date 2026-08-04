package com.aion.recruitment.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="recruitment_applications", uniqueConstraints=@UniqueConstraint(name="uk_application_number",columnNames="applicationNumber"))
public class RecruitmentApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(length=32,unique=true) private String applicationNumber;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="applicant_id",nullable=false) private Applicant applicant;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="program_id",nullable=false) private Program program;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=10) private Category category;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private ApplicationStatus status;
 @Enumerated(EnumType.STRING) @Column(name="eligibility_status",nullable=false,length=30) private EligibilityStatus eligibilityStatus;
 @Column(nullable=false) private boolean termsAccepted;
 @Column(nullable=false,updatable=false) private Instant createdAt; @Column(nullable=false) private Instant updatedAt;
 @PrePersist void create(){createdAt=updatedAt=Instant.now();} @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getApplicationNumber(){return applicationNumber;} public void setApplicationNumber(String v){applicationNumber=v;}
 public Applicant getApplicant(){return applicant;} public void setApplicant(Applicant v){applicant=v;} public Program getProgram(){return program;} public void setProgram(Program v){program=v;}
 public Category getCategory(){return category;} public void setCategory(Category v){category=v;} public ApplicationStatus getStatus(){return status;} public void setStatus(ApplicationStatus v){status=v;}
 public EligibilityStatus getEligibilityStatus(){return eligibilityStatus;} public void setEligibilityStatus(EligibilityStatus v){eligibilityStatus=v;}
 public boolean isTermsAccepted(){return termsAccepted;} public void setTermsAccepted(boolean v){termsAccepted=v;} public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
}
