package com.mentorlab.api.dto;

import java.time.Instant;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class BookingResponseDto {
    Long id;
    Long mentorId;
    Long studentId;
    String topic;
    Instant slotStart;
    String status;
    Instant createdAt;
}
