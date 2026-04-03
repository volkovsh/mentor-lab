package com.mentorlab.api.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.mentorlab.api.domain.LabUser;
import com.mentorlab.api.dto.UserResponseDto;
import com.mentorlab.api.mapper.UserMapper;
import com.mentorlab.api.mapper.UserMapperImpl;
import com.mentorlab.api.repo.LabUserRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MentorServiceTest {

    @Mock
    private LabUserRepository labUserRepository;

    private UserMapper userMapper = new UserMapperImpl();
    private MentorService mentorService;

    @BeforeEach
    void setUp() {
        mentorService = new MentorService(labUserRepository, userMapper);
    }

    @Test
    void listMentors_filtersBySpec() {
        LabUser m = LabUser.builder()
                .id(1L)
                .email("m@x.com")
                .passwordHash("x")
                .role("MENTOR")
                .displayName("M")
                .specialty("Java backend")
                .createdAt(Instant.now())
                .build();
        when(labUserRepository.findAll(org.mockito.ArgumentMatchers.<Specification<LabUser>>any()))
                .thenReturn(List.of(m));

        List<UserResponseDto> list = mentorService.listMentors("java");

        assertThat(list).hasSize(1);
        assertThat(list.get(0).getSpecialty()).containsIgnoringCase("Java");
    }
}
