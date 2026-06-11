package com.pragma.payment.infrastructure;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.springframework.stereotype.Component;

@Component
public class ResilienceConfig {

    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallbackPayment")
    @Retry(name = "paymentService")
    @Bulkhead(name = "paymentService")
    public String processPayment(String paymentDetails) {
        // Placeholder for actual payment processing logic
        return "Payment processed: " + paymentDetails;
    }

    public String fallbackPayment(String paymentDetails, Throwable throwable) {
        return "Fallback: Payment processing failed.";
    }
}