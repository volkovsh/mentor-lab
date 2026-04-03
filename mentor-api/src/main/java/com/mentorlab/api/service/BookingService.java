package com.mentorlab.api.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mentorlab.api.domain.Booking;
import com.mentorlab.api.domain.LabUser;
import com.mentorlab.api.dto.BookingResponseDto;
import com.mentorlab.api.dto.CreateBookingRequest;
import com.mentorlab.api.messaging.BookingEventPublisher;
import com.mentorlab.api.repo.BookingRepository;
import com.mentorlab.api.repo.LabUserRepository;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {

    private final BookingRepository bookingRepository;
    private final LabUserRepository labUserRepository;
    private final BookingEventPublisher bookingEventPublisher;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${mentorlab.kafka.topic}")
    private String kafkaTopic;

    @Transactional
    public BookingResponseDto create(CreateBookingRequest req, String studentEmail) {
        LabUser student = labUserRepository
                .findByEmailIgnoreCase(studentEmail)
                .orElseThrow(() -> new IllegalStateException("Student not found"));
        if (!"STUDENT".equalsIgnoreCase(student.getRole())) {
            throw new IllegalArgumentException("Only students can create bookings");
        }
        LabUser mentor = labUserRepository.findById(req.getMentorId()).orElseThrow();
        if (!"MENTOR".equalsIgnoreCase(mentor.getRole())) {
            throw new IllegalArgumentException("Target user is not a mentor");
        }
        Booking booking = Booking.builder()
                .mentor(mentor)
                .student(student)
                .topic(req.getTopic())
                .slotStart(req.getSlotStart())
                .status("PENDING")
                .createdAt(Instant.now())
                .build();
        Booking saved = bookingRepository.save(booking);
        bookingEventPublisher.publishBookingCreated(saved.getId(), mentor.getId(), student.getId());
        publishKafka(saved);
        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public Optional<BookingResponseDto> findById(Long id) {
        return bookingRepository.findById(id).map(this::toDto);
    }

    private void publishKafka(Booking b) {
        try {
            Map<String, Object> payload = Map.of(
                    "bookingId", b.getId(),
                    "mentorId", b.getMentor().getId(),
                    "studentId", b.getStudent().getId(),
                    "status", b.getStatus());
            String json = objectMapper.writeValueAsString(payload);
            kafkaTemplate.send(kafkaTopic, String.valueOf(b.getId()), json);
            log.info("Kafka booking event bookingId={}", b.getId());
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(e);
        }
    }

    private BookingResponseDto toDto(Booking b) {
        return BookingResponseDto.builder()
                .id(b.getId())
                .mentorId(b.getMentor().getId())
                .studentId(b.getStudent().getId())
                .topic(b.getTopic())
                .slotStart(b.getSlotStart())
                .status(b.getStatus())
                .createdAt(b.getCreatedAt())
                .build();
    }
}
