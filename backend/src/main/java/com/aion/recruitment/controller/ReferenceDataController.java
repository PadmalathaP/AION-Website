package com.aion.recruitment.controller;
import com.aion.recruitment.dto.*; import com.aion.recruitment.service.ReferenceDataService; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/v1")
public class ReferenceDataController {private final ReferenceDataService service;public ReferenceDataController(ReferenceDataService s){service=s;}@GetMapping("/programs")public List<ReferenceResponse> programs(){return service.programs();}@GetMapping("/faculty")public List<FacultyResponse> faculty(){return service.faculty();}@GetMapping("/recruiters")public List<RecruiterResponse> recruiters(){return service.recruiters();}}
