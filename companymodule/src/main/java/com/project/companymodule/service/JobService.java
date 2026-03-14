package com.project.companymodule.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.companymodule.dto.Job;
import com.project.companymodule.exceptionhandler.IdNotFoundException;
import com.project.companymodule.repository.JobRepository;

@Service
public class JobService {
@Autowired
JobRepository jobRepository;
public String InsertJobTitle(Job job) {
	jobRepository.save(job);
	return" Title inserted ";
}
public List<Job> GetAll() {
	List<Job> list= jobRepository.findAll();
	if(list.isEmpty())
		return null;
	else
		return list;
}
public Job GetById(Long id) {
	Optional<Job> oj=jobRepository.findById(id);
	 if(oj.isPresent()) 
	    	return oj.get();
	    	else
	    		throw new IdNotFoundException("Id Not Found");
}
public String SearchJobsByLocation(String location){
	if(location == null || location.isEmpty())
		 jobRepository.findBylocation(location);
	return"location fetched";
}
public String UpdateJob(Long id, Job job) {
	Optional<Job> oj = jobRepository.findById(id);
	if (oj.isPresent())
		{
		job.setId(id);
		jobRepository.save(job);
		return " data updated";
		}
     return " no data found";
}

public String DeleteById(Long id) {
	Optional<Job> oj = jobRepository.findById(id);
	if(oj.isPresent())
	{
	jobRepository.deleteById(id);
		return "data deleted";
	}
		else
	   return "no data found";
}

}
