package com.pragma.payment.domain;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class PaymentService {

    public Mono<String> processPayment(String paymentDetails) {
        // Placeholder for actual payment processing logic
        return Mono.just("Payment processed: " + paymentDetails);
    }
}