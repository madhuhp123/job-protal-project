package com.project.companymodule.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.companymodule.dto.Candidate;
import com.project.companymodule.dto.Company;
import com.project.companymodule.exceptionhandler.IdNotFoundException;
import com.project.companymodule.repository.CandidateRepository;

@Service
public class CandidateService {
@Autowired
CandidateRepository candidateRepository;

@Autowired
CompanyService companyService;

public List<Company> FetchAll() {
	List<Company>  list= companyService.FetchAll();
	if(list.isEmpty())
		return null;
	else
		return list;
}

public String Insertcandidate(Candidate candidate) {
	candidateRepository.save(candidate);
	return"candidate inserted";
}
public List<Candidate> GetAll() {
	List<Candidate> list =candidateRepository.findAll();
	if(list.isEmpty())
		 return null;
		 else 
		  return list;
}
public Candidate GetById(Long id) {
	Optional<Candidate> oc =candidateRepository.findById(id);
    if(oc.isPresent()) 
    	return oc.get();
    	else
        throw new IdNotFoundException("Id Not Found");
}
public String UpdateJob( Long id, Candidate candidate) {
	Optional<Candidate> oc = candidateRepository.findById(candidate.getId());
	if (oc.isPresent())
	{
	candidate.setId(id);
	candidateRepository.save(candidate);
	return " data updated";
	}
 return " no data found";
}
public String DeleteById(Long id) {
	Optional<Candidate> oc = candidateRepository.findById(id);
	if(oc.isPresent())
	{
		candidateRepository.deleteById(id);
		return "data deleted";
	}
		else
	   return "no data found";

}
}
