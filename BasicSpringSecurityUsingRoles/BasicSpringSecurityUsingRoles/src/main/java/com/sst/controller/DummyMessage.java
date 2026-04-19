package com.sst.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/message")
public class DummyMessage {
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/getAdminMessage")
	public ResponseEntity<String> getAdminMessage(){
		return new ResponseEntity<String>("This is response from Admin role based login dummy message.....",HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('USER')")
	@GetMapping("/getUserMessage")
	public ResponseEntity<String> getUserMessage(){
		return new ResponseEntity<String>("This is response from User role based login dummy message.....",HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('PUBLIC')")
	@GetMapping("/getPublicMessage")
	public ResponseEntity<String> getPublicMessage(){
		return new ResponseEntity<String>("This is response from Public or Open to all role based dummy message.....",HttpStatus.OK);
	}
}