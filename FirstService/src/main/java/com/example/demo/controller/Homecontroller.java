package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.SecondClient;

@RestController
@RequestMapping("/first")
public class Homecontroller {
	
	@Autowired
	private SecondClient client;
	
	@GetMapping("/home")
	public String btm() {
		return "Hi Sharath" ;
	}
	@GetMapping("/home1")
	public String btm1() {
		return "Hi Sharath"+"     "+client.getHome() ;
	}
	
	@GetMapping("/home2")
	public List<Object> getAll() {
		return client.getAllNor() ;
	}
	@GetMapping("/home3/{id}")
	public Object getAll1(@PathVariable Long id) {
		return client.getAllNor1(id) ;
	}

}
