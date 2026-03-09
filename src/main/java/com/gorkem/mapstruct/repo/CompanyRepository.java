package com.gorkem.mapstruct.repo;

import com.gorkem.mapstruct.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}