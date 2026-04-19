package com.sst.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/message")
public class DummyMessageController {
	
	@GetMapping("/getMessage")
	public ResponseEntity<String> getMessage(){
		return new ResponseEntity<String>("This is form based security dummy response",HttpStatus.OK);
	}

}
