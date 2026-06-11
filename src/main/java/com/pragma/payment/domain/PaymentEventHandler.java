package com.pragma.payment.domain;

import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class PaymentEventHandler {

    public Flux<String> handlePaymentEvents(Flux<String> paymentEvents) {
        return paymentEvents.flatMap(this::processPaymentEvent);
    }

    private Mono<String> processPaymentEvent(String paymentEvent) {
        // Placeholder for actual payment event handling logic
        return Mono.just("Processed event: " + paymentEvent);
    }
}