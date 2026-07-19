package com.sk.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PageController {
	
	@GetMapping("/admin")
	public ResponseEntity<String> admin() {
		return new ResponseEntity<String>("Admin page",HttpStatus.OK);
	}
	@GetMapping("/user")
	public ResponseEntity<String> user() {
		return new ResponseEntity<String>("User page",HttpStatus.OK);
	}
}
