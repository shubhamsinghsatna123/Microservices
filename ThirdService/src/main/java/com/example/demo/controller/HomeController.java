package com.example.demo.controller;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HomeController {
	
	@GetMapping("/home")
	public String home() {
		return "Home";
	}
	
	@Autowired
	private AmqpTemplate amqpTemplate;

	@PostMapping("/pay")
	public String sendPayment() {
	    double amount = 500.0;
	    amqpTemplate.convertAndSend("p", "order.new", String.valueOf(amount));
	    System.out.println(amount);
	    return "Payment request sent";
	}

}
