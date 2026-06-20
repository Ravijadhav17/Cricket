package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Cricket;
import com.example.demo.service.CricketService;

@RestController
public class CricketController {

	@Autowired
	private CricketService cs;
	
	@GetMapping("display")
	public List<Cricket> displayCricket() {
		return cs.display();
		
	}
	
	@PostMapping("add")
	public void addCricket(CricketController c) {
		cs.add(c);
	}
	
	
	
}
