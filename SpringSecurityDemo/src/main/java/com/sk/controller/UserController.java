package com.sk.controller;



import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sk.entity.LoginResponse;
import com.sk.entity.User;
import com.sk.service.UserService;

@RestController
public class UserController {
	@Autowired
	BCryptPasswordEncoder encoder;
	
	@Autowired
	UserService service;
	
	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome...!";
	}
	
	@PostMapping("/create")
	public ResponseEntity<User> create(@RequestBody User user) {
		User user2 = service.createUser(user);
		return new ResponseEntity<User>(user2,HttpStatus.CREATED);
	}
//	@GetMapping("/login")
//	public ResponseEntity<LoginResponse> login(Authentication auth) {
//		String userName = auth.getName();
//		LoginResponse loginWithUserName = service.loginWithUserName(userName);
//		return new ResponseEntity<LoginResponse>(loginWithUserName, HttpStatus.OK);
//	}
}
