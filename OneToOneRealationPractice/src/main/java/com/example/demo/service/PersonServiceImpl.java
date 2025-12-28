package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Person;
import com.example.demo.repository.PersonRepo;
@Service
public class PersonServiceImpl implements PersonService {
    
	
	@Autowired
	PersonRepo personRepo;
	
	@Override
	public void savePerson(Person p) {
		
		personRepo.save(p);
	}

}
