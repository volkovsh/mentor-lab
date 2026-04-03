package com.mentorlab.api.web;

import com.mentorlab.api.service.SlotSuggestionService;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
public class SlotController {

    private final SlotSuggestionService slotSuggestionService;

    @GetMapping("/hints")
    public Map<String, Object> hints(@RequestParam String mentorEmail) {
        List<String> slots = slotSuggestionService.fetchRemoteSlots(mentorEmail);
        return Map.of("mentorEmail", mentorEmail, "suggestedSlots", slots, "source", "external-calendar-or-fallback");
    }
}
