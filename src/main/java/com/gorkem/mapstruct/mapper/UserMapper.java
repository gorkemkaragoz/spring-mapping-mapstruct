package com.gorkem.mapstruct.mapper;

import com.gorkem.mapstruct.dto.request.UserRequestDto;
import com.gorkem.mapstruct.dto.response.UserResponseDto;
import com.gorkem.mapstruct.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "company" ,ignore = true)
    @Mapping(target = "id",ignore = true)
    User toEntity(UserRequestDto userRequestDto);

    @Mapping(source = "company.name", target = "companyName")
    UserResponseDto toResponseDto(User user);

}
