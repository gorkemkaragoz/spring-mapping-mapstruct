package com.gorkem.mapstruct.mapper;

import com.gorkem.mapstruct.dto.request.CompanyRequestDto;
import com.gorkem.mapstruct.dto.response.CompanyResponseDto;
import com.gorkem.mapstruct.entity.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface CompanyMapper {

    Company toEntity(CompanyRequestDto companyRequestDto);
    CompanyResponseDto toResponseDto(Company company);

}
