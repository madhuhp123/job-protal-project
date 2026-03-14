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
import com.project.companymodule.dto.Company;
import com.project.companymodule.service.CompanyService;

@RestController
@RequestMapping("/company")
public class CompanyController {
@Autowired
CompanyService companyService;
@PostMapping
@ResponseBody
public String InsertCompanyData(@RequestBody Company company) {
	companyService.InsertCompanyData(company);
	return"inserted";
}
@GetMapping("/id/{id}")
public Company  GetData(@PathVariable Long id) {
	return companyService.GetData(id);
}
@GetMapping
public List<Company> FetchAll() {
	return companyService.FetchAll();
}
@PutMapping("/id/{id}")
public String UpdateJob(@PathVariable Long id, @RequestBody Company company) {
	return companyService.UpdateJob(id, company);

}
@DeleteMapping("/id/{id}")
public void DeleteById(@PathVariable Long id) {
	companyService.DeleteById(id);
}

}
