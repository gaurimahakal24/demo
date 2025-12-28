package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.AdharCard;

public interface AdharRepo extends JpaRepository<AdharCard, Integer>{

}
