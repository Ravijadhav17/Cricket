package com.example.demo.service;

import java.util.List;

import com.example.demo.controller.CricketController;
import com.example.demo.model.Cricket;

public interface CricketService {

	void add (CricketController c);
	
	List<Cricket> display();
}
