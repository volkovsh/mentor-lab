package com.mentorlab.api.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BookingKafkaListener {

    @KafkaListener(topics = "${mentorlab.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void onBooking(String payload) {
        log.info("Kafka consumer: {}", payload);
    }
}
