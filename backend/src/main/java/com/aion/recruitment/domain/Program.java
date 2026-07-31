package com.aion.recruitment.domain;
import jakarta.persistence.*;
@Entity @Table(name="programs")
public class Program {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true,length=30) private String code; @Column(nullable=false,length=150) private String name; private boolean active=true;
 protected Program(){} public Program(String code,String name){this.code=code;this.name=name;} public Long getId(){return id;} public String getCode(){return code;} public String getName(){return name;} public boolean isActive(){return active;}
}
