package com.example.ms_payment.config;

import com.example.ms_payment.dto.PaymentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentProducer {

    private final RabbitTemplate rabbitTemplate;

    private static final String EXCHANGE = "payments.events.x";
    private static final String ROUTING_KEY = "payment.success";

    public void sendPaymentSuccess(PaymentEvent event) {

        rabbitTemplate.convertAndSend(
                EXCHANGE,
                ROUTING_KEY,
                event
        );

    }
}
