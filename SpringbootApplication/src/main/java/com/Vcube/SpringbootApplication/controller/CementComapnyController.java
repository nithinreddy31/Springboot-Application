package com.Vcube.SpringbootApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Vcube.SpringbootApplication.model.CementCompany;
import com.Vcube.SpringbootApplication.service.CompanyService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("api/cc")
public class CementComapnyController {

	@Autowired
	CompanyService companyservice;

	@PostMapping("/insert")
	public CementCompany insertcompanydetails(@RequestBody CementCompany cementcompany) {
		return companyservice.insertdetails(cementcompany);
	}

	// ✅ GET BY ID (FOR EDIT)
	@GetMapping("/get/{cid}")
	public CementCompany getcompanydetailsbyid(@PathVariable long cid) {
		return companyservice.getbyid(cid);
	}

	// ✅ GET ALL
	@GetMapping("/getall")
	public List<CementCompany> getall() {
		return companyservice.getAll();
	}

	// ✅ UPDATE
	@PutMapping("/update/{cid}")
	public CementCompany updatecompanydetails(@PathVariable long cid, @RequestBody CementCompany cementcompany) {
		return companyservice.updatedetails(cid, cementcompany);
	}

	// ✅ DELETE
	@DeleteMapping("/delete/{cid}")
	public String deletecompany(@PathVariable long cid) {
		companyservice.deletedetails(cid);
		return "Deleted successfully " + cid;
	}
}
