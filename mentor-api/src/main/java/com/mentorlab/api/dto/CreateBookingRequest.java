package com.mentorlab.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import lombok.Data;

@Data
public class CreateBookingRequest {

    @NotNull
    private Long mentorId;

    @NotBlank
    private String topic;

    @NotNull
    private Instant slotStart;
}
