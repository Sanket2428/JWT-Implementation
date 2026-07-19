package com.sk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sk.entity.LoginResponse;

public interface LoginResponseRepository extends JpaRepository<LoginResponse, Integer> {
	LoginResponse findByUserName(String userName);
}
