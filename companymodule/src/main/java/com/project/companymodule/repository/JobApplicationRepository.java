package com.project.companymodule.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.companymodule.dto.Candidate;
import com.project.companymodule.dto.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
List<JobApplication> findByJobId(Long jid);
List<Candidate> findByCandidateId(Long canid);
}
