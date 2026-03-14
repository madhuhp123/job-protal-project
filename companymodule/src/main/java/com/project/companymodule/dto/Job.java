package com.project.companymodule.dto;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="job")
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;
      private String title;
      private String description;
      private double salary;
      private String location;
      @ManyToOne
      @JoinColumn(name= "company_id")
      private Company company;
      
      @OneToMany(mappedBy = "job")
      private List<JobApplication>applications;
      
      public Job(Long jid) {
		this.id=jid;
	}
      public Job () {
    	  
      }
	  public Company getCompany() {
		return company;
	}
	  public void setCompany(Company company) {
		  this.company = company;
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
	  public String getTitle() {
		  return title;
	  }
	  public void setTitle(String title) {
		  this.title = title;
	  }
	  public String getDescription() {
		  return description;
	  }
	  public void setDescription(String description) {
		  this.description = description;
	  }
	  public double getSalary() {
		  return salary;
	  }
	  public void setSalary(double salary) {
		  this.salary = salary;
	  }
	  public String getLocation() {
		  return location;
	  }
	  public void setLocation(String location) {
		  this.location = location;
	  }
	
}
