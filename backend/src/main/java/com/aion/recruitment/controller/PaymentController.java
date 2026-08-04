package com.aion.recruitment.controller;
import com.aion.recruitment.dto.*; import com.aion.recruitment.service.PaymentService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/applications/{number}")
public class PaymentController {
 private final PaymentService service;public PaymentController(PaymentService s){service=s;}
 @GetMapping("/payment-status") public PaymentStatusResponse get(@PathVariable String number){return service.get(number);}
 @PutMapping("/payment-status") public PaymentStatusResponse update(@PathVariable String number,@Valid @RequestBody PaymentStatusUpdateRequest r){return service.update(number,r);}
 @PostMapping("/payments/order") public PaymentOrderResponse createOrder(@PathVariable String number){return service.createOrder(number);}
 @PostMapping("/payments/success") public PaymentStatusResponse success(@PathVariable String number,@Valid @RequestBody PaymentVerificationRequest r){return service.verify(number,r);}
 @PostMapping("/payments/failure") public PaymentStatusResponse failure(@PathVariable String number,@Valid @RequestBody PaymentFailureRequest r){return service.fail(number,r);}
}
