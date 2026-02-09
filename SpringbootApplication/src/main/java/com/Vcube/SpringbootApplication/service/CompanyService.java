package com.Vcube.SpringbootApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Vcube.SpringbootApplication.model.CementCompany;
import com.Vcube.SpringbootApplication.repo.Repo;
@Service
public class CompanyService {
	@Autowired
	Repo repo;

	public List<CementCompany> getAll() {
		return repo.findAll();
	}

	public CementCompany getbyid(long cid) {
		return repo.findById(cid).orElseThrow();
	}

	public CementCompany insertdetails(CementCompany cementcompany) {
		return repo.save(cementcompany);
	}

	public CementCompany updatedetails(long cid, CementCompany cementcompany) {
		CementCompany existing = getbyid(cid);
		existing.setCementname(cementcompany.getCementname());
		existing.setGrade(cementcompany.getGrade());
		existing.setLocation(cementcompany.getLocation());
		existing.setPrice(cementcompany.getPrice());
		return repo.save(existing);
	}

	public void deletedetails(long cid) {
		CementCompany existing = getbyid(cid);
		repo.delete(existing);
	}

}
