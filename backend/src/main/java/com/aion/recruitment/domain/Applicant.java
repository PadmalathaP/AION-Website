package com.aion.recruitment.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="applicants", uniqueConstraints=@UniqueConstraint(name="uk_applicant_email", columnNames="email"))
public class Applicant {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=120) private String name;
    @Column(nullable=false, length=254) private String email;
    @Column(nullable=false, length=20) private String phone;
    @Column(nullable=false, length=150) private String qualification;
    @Column(nullable=false, precision=5, scale=2) private java.math.BigDecimal percentage;
    @Column(nullable=false) private Integer experienceMonths;
    @Column(length=150) private String collegeName;
    @Column(length=100) private String department;
    @Column(nullable=false, updatable=false) private Instant createdAt;
    @Column(nullable=false) private Instant updatedAt;
    @PrePersist void create(){ createdAt=updatedAt=Instant.now(); }
    @PreUpdate void update(){ updatedAt=Instant.now(); }
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getQualification(){return qualification;} public void setQualification(String v){qualification=v;}
    public java.math.BigDecimal getPercentage(){return percentage;} public void setPercentage(java.math.BigDecimal v){percentage=v;}
    public Integer getExperienceMonths(){return experienceMonths;} public void setExperienceMonths(Integer v){experienceMonths=v;}
    public String getCollegeName(){return collegeName;} public void setCollegeName(String v){collegeName=v;} public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
}
