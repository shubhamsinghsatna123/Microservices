package com.example.demo.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

	public	 static final String EXCHANGE="p";
	public	 static final String ROUTING_KEY="order.new";
		@Bean
	    public TopicExchange exchange() {
	    	return new TopicExchange(EXCHANGE);
	    }
}
