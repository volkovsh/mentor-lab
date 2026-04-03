package com.mentorlab.api.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@RequiredArgsConstructor
@Slf4j
public class SlotSuggestionService {

    private static final String CALENDAR_STUB = "http://127.0.0.1:19999";

    private final RestTemplate restTemplate;

    @CircuitBreaker(name = "externalCalendar", fallbackMethod = "fallbackSlots")
    public List<String> fetchRemoteSlots(String mentorEmail) {
        var uri = UriComponentsBuilder.fromUriString(CALENDAR_STUB)
                .path("/slots")
                .queryParam("mentor", mentorEmail)
                .build()
                .toUri();
        ResponseEntity<List<String>> response =
                restTemplate.exchange(uri, HttpMethod.GET, null, new ParameterizedTypeReference<>() {});
        List<String> body = response.getBody();
        return body == null ? Collections.emptyList() : body;
    }

    List<String> fallbackSlots(String mentorEmail, Throwable t) {
        log.warn("externalCalendar circuit / error for {}: {}", mentorEmail, String.valueOf(t.getMessage()));
        return List.of("10:00", "14:00", "16:00");
    }
}
