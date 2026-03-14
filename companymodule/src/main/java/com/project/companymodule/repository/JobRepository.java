package com.project.companymodule.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.companymodule.dto.Job;

public interface JobRepository  extends JpaRepository<Job, Long>{
List<Job> findBylocation(String location);

}
