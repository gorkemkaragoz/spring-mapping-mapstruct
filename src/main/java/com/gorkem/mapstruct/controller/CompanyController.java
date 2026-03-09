package com.gorkem.mapstruct.controller;

import com.gorkem.mapstruct.dto.request.CompanyRequestDto;
import com.gorkem.mapstruct.dto.response.CompanyResponseDto;
import com.gorkem.mapstruct.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping
    public List<CompanyResponseDto> getAll(){
        return companyService.getAllCompanies();
    }

    @GetMapping("/{companyId}")
    public CompanyResponseDto getOne(@PathVariable Long companyId){
        return companyService.getOneCompany(companyId);
    }

    @PostMapping
    public CompanyResponseDto create(@RequestBody CompanyRequestDto companyRequestDto){
        return companyService.createCompany(companyRequestDto);
    }

    @PutMapping("/{companyId}")
    public CompanyResponseDto update(@PathVariable Long companyId, @RequestBody CompanyRequestDto companyRequestDto){
        return companyService.updateCompany(companyId, companyRequestDto);
    }

    @DeleteMapping("/{companyId}")
    public void delete(@PathVariable Long companyId){
        companyService.deleteOneCompany(companyId);
    }
}