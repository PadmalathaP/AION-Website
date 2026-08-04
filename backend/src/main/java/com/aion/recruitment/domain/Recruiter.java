package com.aion.recruitment.domain;
import jakarta.persistence.*;
@Entity @Table(name="recruiters")
public class Recruiter {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,length=150) private String name; @Column(length=120) private String organization; @Column(length=254) private String contactEmail; @Column(name="is_active") private boolean active=true;
 protected Recruiter(){} public Long getId(){return id;} public String getName(){return name;} public String getOrganization(){return organization;} public String getContactEmail(){return contactEmail;} public boolean isActive(){return active;}
}
