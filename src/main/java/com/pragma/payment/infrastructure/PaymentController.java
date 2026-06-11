package com.pragma.payment.infrastructure;

import com.pragma.payment.domain.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Mono<String> processPayment(@RequestBody String paymentDetails) {
        return paymentService.processPayment(paymentDetails);
    }
}