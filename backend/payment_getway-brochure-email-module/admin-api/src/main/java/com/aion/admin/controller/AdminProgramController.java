package com.aion.admin.controller;

import com.aion.admin.entity.Program;
import com.aion.admin.repository.ProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/programs")
public class AdminProgramController {

    @Autowired
    private ProgramRepository programRepository;

    @GetMapping
    public List<Program> getAll() {
        return programRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Program> create(@RequestBody Program program) {
        Program saved = programRepository.save(program);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Program> update(@PathVariable Long id, @RequestBody Program updated) {
        return programRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setShortCode(updated.getShortCode());
            existing.setDescription(updated.getDescription());
            existing.setDuration(updated.getDuration());
            existing.setIsActive(updated.getIsActive());
            return ResponseEntity.ok(programRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!programRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        programRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}