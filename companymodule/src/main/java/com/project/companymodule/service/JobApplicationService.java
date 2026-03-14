package com.project.companymodule.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.companymodule.dto.Candidate;
import com.project.companymodule.dto.JobApplication;
import com.project.companymodule.exceptionhandler.IdNotFoundException;
import com.project.companymodule.repository.JobApplicationRepository;

@Service
public class JobApplicationService {
@Autowired
JobApplicationRepository applicationRepository;

public String CreateApplication(JobApplication application) {
	applicationRepository.save(application);
	return"application applied";
}
public List<JobApplication> GetAllApplication() {
	List<JobApplication>list=applicationRepository.findAll();
	if(list.isEmpty())
		return null;
	else
		return list;
}
public List<JobApplication> GetApplicationByJob(Long jid) {
 List<JobApplication>list=applicationRepository.findByJobId(jid);
	if(jid==null)
		return list;
	else 
		throw new IdNotFoundException("Id Not Found");
}
public List<Candidate> GetApplicationByCandidate(Long canid) {
	List<Candidate> list=applicationRepository.findByCandidateId(canid);
	if(list==null)
		return null;
		else
			throw new IdNotFoundException("Id Not Found");
}
}
