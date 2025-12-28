package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AdharDto;
import com.example.demo.entity.AdharCard;
import com.example.demo.service.AdharService;

@RestController
public class AdharController {
	
	@Autowired
	AdharService adharService;
	
	@PostMapping("Adhar")
	ResponseEntity addAdhar(@RequestBody AdharDto a) {
		adharService.saveAdhar(a);
		return new ResponseEntity(HttpStatus.CREATED);
		
	}
	

}
