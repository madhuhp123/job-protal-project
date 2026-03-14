package com.project.companymodule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.companymodule.dto.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

}
