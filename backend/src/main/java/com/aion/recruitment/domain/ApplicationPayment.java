package com.aion.recruitment.domain;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="application_payments")
public class ApplicationPayment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="application_id",nullable=false,unique=true) private RecruitmentApplication application;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private PaymentStatus status;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal amount;
 @Column(name="order_id",length=100,unique=true) private String orderId;
 @Column(name="payment_id",length=100,unique=true) private String paymentId;
 @Column(length=100,unique=true) private String transactionReference;
 @Column(name="failure_reason",length=500) private String failureReason;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt; @Column(name="updated_at",nullable=false) private Instant updatedAt;
 @PrePersist void create(){createdAt=updatedAt=Instant.now();} @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public RecruitmentApplication getApplication(){return application;} public void setApplication(RecruitmentApplication v){application=v;} public PaymentStatus getStatus(){return status;} public void setStatus(PaymentStatus v){status=v;} public String getTransactionReference(){return transactionReference;} public void setTransactionReference(String v){transactionReference=v;} public Instant getUpdatedAt(){return updatedAt;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;} public String getOrderId(){return orderId;} public void setOrderId(String v){orderId=v;} public String getPaymentId(){return paymentId;} public void setPaymentId(String v){paymentId=v;} public String getFailureReason(){return failureReason;} public void setFailureReason(String v){failureReason=v;} public Instant getCreatedAt(){return createdAt;}
}
