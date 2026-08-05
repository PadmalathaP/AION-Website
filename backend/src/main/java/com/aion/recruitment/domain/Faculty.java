package com.aion.recruitment.domain;
import jakarta.persistence.*;
@Entity @Table(name="faculty")
public class Faculty {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,length=150) private String name; @Column(length=150) private String department; @Column(length=150) private String designation; @Column(name="is_active") private boolean active=true;
 protected Faculty(){} public Long getId(){return id;} public String getName(){return name;} public String getDepartment(){return department;} public String getDesignation(){return designation;} public boolean isActive(){return active;}
}
