package com.Vcube.SpringbootApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Vcube.SpringbootApplication.model.User;

public interface UserRepo extends JpaRepository<User, Long> {
	User findByUsername(String username);

}
