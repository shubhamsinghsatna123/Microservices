package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Normal;
import com.example.demo.repo.NormalRepo;

@RestController
@RequestMapping("/second")
public class HomeController {
	
	@Autowired
	NormalRepo normalRepo;
	
	@GetMapping("/home")
	public String home2() {
		return "Hi Satyam";
	}
	
//	@PostMapping("/normal")
//	public Normal setNormal(@RequestBody Normal normal) {
//		return normalRepo.save(normal);
//	}
	@PostMapping("/normal")
	public Normal setNormal(@RequestParam Long id,@RequestParam String name,@RequestParam String city) {
		Normal normal=new Normal();
		normal.setCity(city);
		normal.setId(id);
		normal.setName(name);
		return normalRepo.save(normal);
	}
	@GetMapping("/all")
	public List<Normal> getAllData() {
		return normalRepo.findAll();
	}
	
	@GetMapping("/data/{id}")
	public Normal getAllData1(@PathVariable Long id) {
		return normalRepo.findById(id).get();
	}

}
