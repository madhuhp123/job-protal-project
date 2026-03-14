package com.project.companymodule.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.companymodule.dto.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long>{

}
