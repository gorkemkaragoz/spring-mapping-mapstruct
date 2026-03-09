package com.gorkem.mapstruct.dto.request;

public record CompanyRequestDto(
        String name,
        String industry,
        String city
) {}