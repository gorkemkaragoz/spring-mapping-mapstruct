package com.gorkem.mapstruct.dto.response;

import java.util.List;

public record CompanyResponseDto(
        Long id,
        String name,
        String industry,
        String city,
        List<UserResponseDto> users
) {}