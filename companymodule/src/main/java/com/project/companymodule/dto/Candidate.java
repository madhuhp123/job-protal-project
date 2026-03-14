package com.project.companymodule.dto;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="candidate")
public class Candidate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
     private String name;
     private String email;
     private String skills;
     private Integer experience;
     @OneToMany(mappedBy = "candidate")
     private List<JobApplication>applications;
     public Candidate(Long canid) {
		this.id=canid;
	}
     public Candidate() {
    	 
     }
	 public List<JobApplication> getApplications() {
		return applications;
	}
	 public void setApplications(List<JobApplication> applications) {
		 this.applications = applications;
	 }
	 public Long getId() {
		return id;
	}
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public String getSkills() {
		 return skills;
	 }
	 public void setSkills(String skills) {
		 this.skills = skills;
	 }
	 public Integer getExperience() {
		 return experience;
	 }
	 public void setExperience(Integer experience) {
		 this.experience = experience;
	 }
	
     
}
