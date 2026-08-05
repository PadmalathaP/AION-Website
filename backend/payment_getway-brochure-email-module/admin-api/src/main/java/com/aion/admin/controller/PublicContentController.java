package com.aion.admin.controller;

import com.aion.admin.entity.Faculty;
import com.aion.admin.entity.Program;
import com.aion.admin.entity.Recruiter;
import com.aion.admin.repository.FacultyRepository;
import com.aion.admin.repository.ProgramRepository;
import com.aion.admin.repository.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
public class PublicContentController {

    @Autowired private ProgramRepository programRepository;
    @Autowired private FacultyRepository facultyRepository;
    @Autowired private RecruiterRepository recruiterRepository;

    @GetMapping("/programs")
    public List<Program> getPrograms() {
        return programRepository.findAll();
    }

    @GetMapping("/faculty")
    public List<Faculty> getFaculty(@RequestParam(required = false) String type) {
        if (type == null) {
            return facultyRepository.findAll();
        }
        Faculty.FacultyType facultyType = Faculty.FacultyType.valueOf(type.toUpperCase());
        return facultyRepository.findByFacultyType(facultyType);
    }

    @GetMapping("/recruiters")
    public List<Recruiter> getRecruiters() {
        return recruiterRepository.findAll();
    }
}