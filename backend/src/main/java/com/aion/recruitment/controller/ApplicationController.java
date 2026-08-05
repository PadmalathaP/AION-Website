package com.aion.recruitment.controller;
import com.aion.recruitment.dto.*; import com.aion.recruitment.service.ApplicationService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/applications")
public class ApplicationController {
 private final ApplicationService service;public ApplicationController(ApplicationService s){service=s;}
 @PostMapping public ResponseEntity<ApplicationResponse> submit(@Valid @RequestBody ApplicationSubmitRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.submit(r));}
 @GetMapping("/{number}") public ApplicationResponse get(@PathVariable String number){return service.get(number);}
 @GetMapping("/id/{id}") public ApplicationResponse getById(@PathVariable Long id){return service.get(id);}
 @GetMapping("/reference/{number}") public ApplicationResponse getByReference(@PathVariable String number){return service.get(number);}
 @GetMapping("/{number}/status") public ApplicationStatusResponse status(@PathVariable String number){return service.status(number);}
 @PostMapping("/check-eligibility") public EligibilityResponse checkEligibility(@Valid @RequestBody EligibilityCheckRequest r){return service.checkEligibility(r);}
 @PutMapping("/{number}") public ApplicationResponse update(@PathVariable String number,@Valid @RequestBody ApplicationUpdateRequest r){return service.update(number,r);}
}
