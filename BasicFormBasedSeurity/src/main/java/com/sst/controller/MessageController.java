package com.sst.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("")
public class MessageController {

	@GetMapping("/getMessage")
	public ResponseEntity<String> getMessage() {
		return new ResponseEntity<String>("Welcome to basic form based security details.....",HttpStatus.OK);
	}
}
