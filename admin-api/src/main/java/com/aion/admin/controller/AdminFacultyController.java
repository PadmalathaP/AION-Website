package com.aion.admin.controller;

import com.aion.admin.entity.Faculty;
import com.aion.admin.repository.FacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/faculty")
public class AdminFacultyController {

    @Autowired
    private FacultyRepository facultyRepository;

    @GetMapping
    public List<Faculty> getAll() {
        return facultyRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Faculty> create(@RequestBody Faculty faculty) {
        return ResponseEntity.ok(facultyRepository.save(faculty));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Faculty> update(@PathVariable Long id, @RequestBody Faculty updated) {
        return facultyRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setDesignation(updated.getDesignation());
            existing.setFacultyType(updated.getFacultyType());
            existing.setPhotoUrl(updated.getPhotoUrl());
            existing.setDepartment(updated.getDepartment());
            existing.setIsActive(updated.getIsActive());
            return ResponseEntity.ok(facultyRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!facultyRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        facultyRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}