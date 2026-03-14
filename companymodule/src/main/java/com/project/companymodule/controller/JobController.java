package com.project.companymodule.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.companymodule.dto.Job;
import com.project.companymodule.service.JobService;

@RestController
@RequestMapping("/jobs")
public class JobController {
@Autowired
JobService jobService;
@PostMapping
@ResponseBody
public String InsertJobTitle(@RequestBody Job job) {
return jobService.InsertJobTitle(job);
}
@GetMapping
public List<Job> GetAll() {
return	jobService.GetAll();
}
@GetMapping("/id/{id}")
public Job GetById(@PathVariable Long id) {
	return jobService.GetById(id);
}
@GetMapping("/search")
public String SearchJobsByLocation(@RequestParam String location){
	return jobService.SearchJobsByLocation(location);
}
@PutMapping("/id/{id}")
public String UpdateJob(@PathVariable Long id, @RequestBody Job job) {
	return jobService.UpdateJob(id, job);
}
@DeleteMapping("/id/{id}")
public String DeleteById(@PathVariable Long id) {
	return jobService.DeleteById(id);
}
}
