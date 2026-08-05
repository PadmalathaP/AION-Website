package com.aion.recruitment.domain;
import jakarta.persistence.*;
@Entity @Table(name="programs")
public class Program {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(name="short_code",nullable=false,unique=true,length=20) private String code; @Column(nullable=false,length=100) private String name; @Column(name="is_active") private boolean active=true;
 protected Program(){} public Program(String code,String name){this.code=code;this.name=name;} public Long getId(){return id;} public String getCode(){return code;} public String getName(){return name;} public boolean isActive(){return active;}
}
