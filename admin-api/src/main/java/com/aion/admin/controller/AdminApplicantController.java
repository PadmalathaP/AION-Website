package com.aion.admin.controller;

import com.aion.admin.entity.Applicant;
import com.aion.admin.repository.ApplicantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/applicants")
public class AdminApplicantController {

    @Autowired
    private ApplicantRepository applicantRepository;

    @GetMapping
    public List<Applicant> getAll() {
        return applicantRepository.findAll();
    }

    @GetMapping("/{id}")
    public Applicant getOne(@PathVariable Long id) {
        return applicantRepository.findById(id).orElse(null);
    }
}