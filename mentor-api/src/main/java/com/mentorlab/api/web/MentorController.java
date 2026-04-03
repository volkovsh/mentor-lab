package com.mentorlab.api.web;

import com.mentorlab.api.dto.UserResponseDto;
import com.mentorlab.api.service.MentorService;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mentors")
@RequiredArgsConstructor
public class MentorController {

    private final MentorService mentorService;

    @GetMapping
    public List<UserResponseDto> list(@RequestParam(required = false) String specialty) {
        return mentorService.listMentors(specialty);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> byId(@PathVariable Long id) {
        return mentorService.getMentor(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/stats/specialty-prefix")
    public Map<String, Long> stats() {
        return mentorService.countMentorsBySpecialtyPrefix();
    }
}
