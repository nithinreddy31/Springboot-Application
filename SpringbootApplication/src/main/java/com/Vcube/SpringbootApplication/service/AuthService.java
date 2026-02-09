package com.Vcube.SpringbootApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Vcube.SpringbootApplication.model.User;
import com.Vcube.SpringbootApplication.repo.UserRepo;

@Service
public class AuthService {

	@Autowired
	private UserRepo userRepo;

	public boolean validateUser(String username, String password) {
		User user = userRepo.findByUsername(username);
		return user != null;
	}

	public boolean login(String username, String password) {
		User exsistUser = userRepo.findByUsername(username);

		if (exsistUser == null) {
			return false;
		}

		if (exsistUser.getPassword().equals(password)) {
			return true;
		}

		return false;
	}
}