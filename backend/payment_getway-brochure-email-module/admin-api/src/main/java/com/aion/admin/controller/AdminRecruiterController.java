package com.aion.admin.controller;

import com.aion.admin.entity.Recruiter;
import com.aion.admin.repository.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/recruiters")
public class AdminRecruiterController {

    @Autowired
    private RecruiterRepository recruiterRepository;

    @GetMapping
    public List<Recruiter> getAll() {
        return recruiterRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Recruiter> create(@RequestBody Recruiter recruiter) {
        return ResponseEntity.ok(recruiterRepository.save(recruiter));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recruiter> update(@PathVariable Long id, @RequestBody Recruiter updated) {
        return recruiterRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setLogoUrl(updated.getLogoUrl());
            existing.setDisplayOrder(updated.getDisplayOrder());
            existing.setIsActive(updated.getIsActive());
            return ResponseEntity.ok(recruiterRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!recruiterRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        recruiterRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}