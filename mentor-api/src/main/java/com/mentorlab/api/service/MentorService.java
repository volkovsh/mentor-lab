package com.mentorlab.api.service;

import com.mentorlab.api.domain.LabUser;
import com.mentorlab.api.dto.UserResponseDto;
import com.mentorlab.api.mapper.UserMapper;
import com.mentorlab.api.repo.LabUserRepository;
import com.mentorlab.api.repo.LabUserSpecifications;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MentorService {

    private final LabUserRepository labUserRepository;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    public List<UserResponseDto> listMentors(String specialtyFragment) {
        Specification<LabUser> spec = Specification.where(LabUserSpecifications.roleIs("MENTOR"))
                .and(LabUserSpecifications.specialtyContains(specialtyFragment));
        return labUserRepository.findAll(spec).stream()
                .map(userMapper::toDto)
                .sorted(Comparator.comparing(UserResponseDto::getDisplayName))
                .toList();
    }

    @Cacheable(value = "mentors", key = "#id")
    @Transactional(readOnly = true)
    public Optional<UserResponseDto> getMentor(Long id) {
        return labUserRepository
                .findById(id)
                .filter(u -> "MENTOR".equalsIgnoreCase(u.getRole()))
                .map(userMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Map<String, Long> countMentorsBySpecialtyPrefix() {
        Specification<LabUser> spec = LabUserSpecifications.roleIs("MENTOR");
        return labUserRepository.findAll(spec).stream()
                .map(LabUser::getSpecialty)
                .filter(s -> s != null && !s.isBlank())
                .map(s -> s.length() >= 2 ? s.substring(0, 2).toUpperCase() : s.toUpperCase())
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
    }
}
