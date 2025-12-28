package com.example.demo.entity;

import org.springframework.boot.autoconfigure.web.WebProperties.Resources.Chain.Strategy;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Person {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String nameperson;
	
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="adhar_id",referencedColumnName = "adhrno")
	private AdharCard adharid;
	
	
	
	
	public int getId() {
		return id;
	}
	public AdharCard getAdharid() {
		return adharid;
	}
	public void setAdharid(AdharCard adharid) {
		this.adharid = adharid;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	


}
