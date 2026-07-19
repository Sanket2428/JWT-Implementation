package com.sk.service.impl;

import java.time.LocalDateTime;
import java.util.Optional;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.sk.entity.LoginResponse;
import com.sk.entity.User;
import com.sk.exceptions.EntityNotFound;
import com.sk.repository.LoginResponseRepository;
import com.sk.repository.userRepository;
import com.sk.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	@Autowired
	userRepository repo;
	@Autowired
	LoginResponseRepository loginRepo;
	@Autowired
	BCryptPasswordEncoder encoder;
	public User createUser(User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		if(user.getUserName().startsWith("super")) {
			user.setRole("admin");
		}
		else {
			user.setRole("user");
		}
		repo.save(user);
		return user;
	}
	@Override
	public LoginResponse loginWithUserName(String userName) {
		Optional<User> byUserName = repo.findByUserName(userName);
		if(!byUserName.isPresent()) {
	        throw new EntityNotFound("User not registered");
	    }
		User user = byUserName.get();
		LoginResponse login = loginRepo.findByUserName(userName);

	    if(login == null) {

	        login = new LoginResponse();

	        login.setUserName(user.getUserName());
	        login.setRole(user.getRole());

	        login.setLoginDateTime(LocalDateTime.now());
	        login.setLastLoginDateTime(null);

	    } else {

	        login.setLastLoginDateTime(login.getLoginDateTime());

	        login.setLoginDateTime(LocalDateTime.now());

	        login.setRole(user.getRole());
	    }

	    return loginRepo.save(login);
	}
}
