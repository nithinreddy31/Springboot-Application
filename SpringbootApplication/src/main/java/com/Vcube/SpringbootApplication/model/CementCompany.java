package com.Vcube.SpringbootApplication.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "companydetails")

@Data
public class CementCompany {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	long cid;
	String cementname;
	String grade;
	String location;
	double price;

}
