package com.Vcube.SpringbootApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Vcube.SpringbootApplication.model.CementCompany;

public interface Repo extends JpaRepository<CementCompany,Long> {
	

}
