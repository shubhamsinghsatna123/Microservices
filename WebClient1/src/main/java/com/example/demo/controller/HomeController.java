package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@RestController
public class HomeController {
	
	@Autowired
	WebClient client;
	@GetMapping("/fetch")
	public Mono<String> getAllData(){
		return client.get()
		.uri("/all")
		.retrieve()
		.bodyToMono(String.class);
	}
	
	@PostMapping("/adding")
	public Mono<Object> setData(@RequestParam Long id,
	                            @RequestParam String name,
	                            @RequestParam String city) {
	    return client.post()
	            .uri(uriBuilder -> uriBuilder
	                .path("/normal")
	                .queryParam("id", id)
	                .queryParam("name", name)
	                .queryParam("city", city)
	                .build())
	            .retrieve()
	            .bodyToMono(Object.class);
	}


}
