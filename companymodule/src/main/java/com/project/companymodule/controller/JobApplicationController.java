package com.project.companymodule.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.companymodule.dto.Candidate;
import com.project.companymodule.dto.Job;
import com.project.companymodule.dto.JobApplication;
import com.project.companymodule.service.JobApplicationService;
@RestController
@RequestMapping("/jobapplication")
public class JobApplicationController {
@Autowired
JobApplicationService jobApplicationService;

@PostMapping("/{jid}/{canid}")
public String CreateApplication (@PathVariable Long jid,@PathVariable Long canid) {
	JobApplication application=new JobApplication();
	application.setJob(new Job(jid));
	application.setCandidate(new Candidate(canid));
	application.setAppliedDate(LocalDate.now());
	application.setStatus("applied");
	return jobApplicationService.CreateApplication(application);
	
}
public List<JobApplication> GetAllApplication(){
	return jobApplicationService.GetAllApplication();
}
@GetMapping("/job/{jid}")
public List<JobApplication> GetApplicationByJob(@PathVariable Long jid) {
	return jobApplicationService.GetApplicationByJob(jid);
}
@GetMapping("/candidate/{canid}")
public List<Candidate> GetApplicationByCandidate(@PathVariable Long canid) {
	return jobApplicationService.GetApplicationByCandidate(canid);
}
}
