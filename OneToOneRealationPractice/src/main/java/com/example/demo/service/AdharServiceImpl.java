package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AdharDto;
import com.example.demo.entity.AdharCard;
import com.example.demo.entity.Person;
import com.example.demo.repository.AdharRepo;
import com.example.demo.repository.PersonRepo;

@Service
public class AdharServiceImpl implements AdharService{
	
	@Autowired
    AdharRepo adharRepo;
	
	@Autowired
    PersonRepo personRepo;

	@Override
	public void saveAdhar(AdharDto d) {
		
		AdharCard a = new AdharCard();
		a.setAdhrno(d.getAdhrno());
		a.setDate(d.getDate());
		
		Person p = personRepo.findById(d.getPersonid()).get();
		
		p.setAdharid(a);
		personRepo.save(p);
		
		
	}

}
