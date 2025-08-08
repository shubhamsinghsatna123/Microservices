package com.example.demo.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(name="FirstService",url="http://localhost:8084" ,value="FirstService")
//@FeignClient(name="SECONDSERVICE" )
public interface SecondClient {


	@GetMapping("/second/home")
	public String getHome();
	
	@GetMapping("/second/all")
	public List<Object>getAllNor();
	
	@GetMapping("/second/data/{id}")
	public Object getAllNor1(@PathVariable Long id);
}
