package com.aion.recruitment.controller;
import com.aion.recruitment.dto.*; import com.aion.recruitment.service.ApplicantService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/applicants")
public class ApplicantController {private final ApplicantService service;public ApplicantController(ApplicantService s){service=s;}@PostMapping public ResponseEntity<ApplicantResponse> register(@Valid @RequestBody ApplicantRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.register(r));}}
