package com.example.demo.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConsumerConfig {

public static final String EXCHANGE="p";
	
	public static final String QUEUE="inventory-queue";
	
	public static final String ROUTING_KEY="order.new";
	
	@Bean
	public Queue queue() {
		return new  Queue(QUEUE,false);
	}
	@Bean
  public TopicExchange exchange() {
	  return new TopicExchange(EXCHANGE);
  }
	@Bean
	
	public Binding binding(Queue queue,TopicExchange exchange) {
		return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
	}
}
