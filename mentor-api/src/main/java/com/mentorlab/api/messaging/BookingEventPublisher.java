package com.mentorlab.api.messaging;

import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class BookingEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${mentorlab.rabbit.exchange}")
    private String exchange;

    @Value("${mentorlab.rabbit.routing-key}")
    private String routingKey;

    public void publishBookingCreated(Long bookingId, Long mentorId, Long studentId) {
        Map<String, Object> payload =
                Map.of("bookingId", bookingId, "mentorId", mentorId, "studentId", studentId);
        rabbitTemplate.convertAndSend(exchange, routingKey, payload);
        log.info("RabbitMQ booking.created bookingId={}", bookingId);
    }
}
