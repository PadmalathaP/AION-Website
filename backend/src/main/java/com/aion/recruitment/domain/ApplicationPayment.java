package com.aion.recruitment.domain;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="application_payments")
public class ApplicationPayment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="application_id",nullable=false,unique=true) private RecruitmentApplication application;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private PaymentStatus status;
 @Column(length=100,unique=true) private String transactionReference; @Column(nullable=false) private Instant updatedAt;
 @PrePersist @PreUpdate void timestamp(){updatedAt=Instant.now();}
 public Long getId(){return id;} public RecruitmentApplication getApplication(){return application;} public void setApplication(RecruitmentApplication v){application=v;} public PaymentStatus getStatus(){return status;} public void setStatus(PaymentStatus v){status=v;} public String getTransactionReference(){return transactionReference;} public void setTransactionReference(String v){transactionReference=v;} public Instant getUpdatedAt(){return updatedAt;}
}
