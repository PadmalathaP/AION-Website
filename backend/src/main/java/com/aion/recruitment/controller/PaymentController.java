package com.aion.recruitment.controller;
import com.aion.recruitment.dto.*; import com.aion.recruitment.service.PaymentService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/applications/{number}/payment-status")
public class PaymentController {private final PaymentService service;public PaymentController(PaymentService s){service=s;}@GetMapping public PaymentStatusResponse get(@PathVariable String number){return service.get(number);}@PutMapping public PaymentStatusResponse update(@PathVariable String number,@Valid @RequestBody PaymentStatusUpdateRequest r){return service.update(number,r);}}
