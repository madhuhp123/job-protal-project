package com.project.companymodule.dto;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="jobapplication")
public class JobApplication {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private LocalDate appliedDate;
        private String status;
        @ManyToOne
        @JoinColumn(name = "job_id")
        private Job job;
        @ManyToOne
        @JoinColumn(name = "candidate_id")
        private Candidate candidate;
        
		public Job getJob() {
			return job;
		}
		public void setJob(Job job) {
			this.job = job;
		}
		public Candidate getCandidate() {
			return candidate;
		}
		public void setCandidate(Candidate candidate) {
			this.candidate = candidate;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public LocalDate getAppliedDate() {
			return appliedDate;
		}
		public void setAppliedDate(LocalDate appliedDate) {
			this.appliedDate = appliedDate;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
        
}
