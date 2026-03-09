package com.gorkem.mapstruct.service;

import com.gorkem.mapstruct.dto.request.CompanyRequestDto;
import com.gorkem.mapstruct.dto.response.CompanyResponseDto;

import java.util.List;

public interface CompanyService {
    List<CompanyResponseDto> getAllCompanies();
    CompanyResponseDto getOneCompany(Long companyId);
    CompanyResponseDto createCompany(CompanyRequestDto companyRequestDto);
    CompanyResponseDto updateCompany(Long companyId, CompanyRequestDto companyRequestDto);
    void deleteOneCompany(Long companyId);
}
