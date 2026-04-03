package com.mentorlab.api.mapper;

import com.mentorlab.api.domain.LabUser;
import com.mentorlab.api.dto.UserResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserResponseDto toDto(LabUser user);
}
