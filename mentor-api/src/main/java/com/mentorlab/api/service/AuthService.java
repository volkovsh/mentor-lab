package com.mentorlab.api.service;

import com.mentorlab.api.domain.LabUser;
import com.mentorlab.api.dto.TokenResponse;
import com.mentorlab.api.repo.LabUserRepository;
import com.mentorlab.api.security.TokenService;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final LabUserRepository labUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public Optional<TokenResponse> login(String email, String rawPassword) {
        return labUserRepository
                .findByEmailIgnoreCase(email)
                .filter(u -> passwordEncoder.matches(rawPassword, u.getPasswordHash()))
                .map(u -> new TokenResponse(tokenService.createToken(u.getEmail(), u.getRole()), "Bearer"));
    }
}
