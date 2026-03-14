package com.project.companymodule.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.companymodule.dto.Company;
import com.project.companymodule.exceptionhandler.IdNotFoundException;
import com.project.companymodule.repository.CompanyRepository;

@Service
public class CompanyService {
@Autowired
CompanyRepository companyRepository;

public String InsertCompanyData(Company company) {
	companyRepository.save(company);
	return"company data inserted";
}
public Company  GetData(Long id) {
 Optional<Company> oc =companyRepository.findById(id);
    if(oc.isPresent()) 
    	return oc.get();
    	else
        throw new IdNotFoundException("Id Not Found");
    }
public List<Company> FetchAll() {
	List<Company> list =companyRepository.findAll();
	if(list.isEmpty())
		 return null;
		 else 
		  return list;
}
public String UpdateJob(Long id,Company company) {
	Optional<Company> oc = companyRepository.findById(company.getId());
	if (oc.isPresent())
	{
	company.setId(id);
	companyRepository.save(company);
	return " data updated";
	}
 return " no data found";
		}
public String DeleteById(Long id) {
	Optional<Company> o = companyRepository.findById(id);
	if(o.isPresent())
	{
		companyRepository.deleteById(id);
		return "data deleted";
	}
		else
	   return "no data found";

}
}


