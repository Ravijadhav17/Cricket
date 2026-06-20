package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Cricket;
@Service
public class CricketServiceImpl  {

	@Autowired
	private CricketRepository cr;
	
	
	public void add(Cricket c) {
		cr.save(c);
	}
	
	@Override
	public List<Cricket> display() {
		return cr.findAll();
	}
}
