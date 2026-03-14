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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.project.companymodule.dto.Candidate;
import com.project.companymodule.service.CandidateService;

@RestController
@RequestMapping("/candidate")
public class CandidateController {
@Autowired
CandidateService candidateService;
@PostMapping
@ResponseBody
public String Insertcandidate(@RequestBody Candidate candidate ) {
	return candidateService.Insertcandidate(candidate);
}
@GetMapping
public List<Candidate> GetAll() {
	return candidateService.GetAll();
}
@GetMapping("/id/{id}")
public Candidate GetById(@PathVariable Long id) {
	 return candidateService.GetById(id);
}
@PutMapping("/id{id}")
public String UpdateJob(@PathVariable Long id, @RequestBody Candidate job) {
	return candidateService.UpdateJob(id, job);
}
@DeleteMapping("/id/{id}")
public String DeleteById(@PathVariable Long id) {
	return candidateService.DeleteById(id);
}
}
