package com.mentorlab.api.service;

import com.mentorlab.api.domain.LabUser;
import com.mentorlab.api.dto.RegisterRequest;
import com.mentorlab.api.dto.UserResponseDto;
import com.mentorlab.api.mapper.UserMapper;
import com.mentorlab.api.repo.LabUserRepository;
import java.time.Instant;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserRegistrationService {

    private final LabUserRepository labUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Transactional
    public UserResponseDto register(RegisterRequest request) {
        String role = request.getRole().toUpperCase();
        if ("MENTOR".equals(role)
                && (request.getSpecialty() == null || request.getSpecialty().isBlank())) {
            throw new IllegalArgumentException("Mentor must have specialty");
        }
        Optional<LabUser> existing = labUserRepository.findByEmailIgnoreCase(request.getEmail());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
        LabUser user = LabUser.builder()
                .email(request.getEmail().toLowerCase())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .displayName(Optional.ofNullable(request.getDisplayName())
                        .orElse(request.getEmail()))
                .specialty("MENTOR".equals(role) ? request.getSpecialty() : null)
                .createdAt(Instant.now())
                .build();
        LabUser saved = labUserRepository.save(user);
        log.info("Registered lab user id={} role={}", saved.getId(), saved.getRole());
        return userMapper.toDto(saved);
    }
}
