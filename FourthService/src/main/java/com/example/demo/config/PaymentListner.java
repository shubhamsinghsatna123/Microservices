package com.example.demo.config;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
 
 
@Component
public class PaymentListner {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = RabbitMQConsumerConfig.QUEUE)
    public void paymentProcess(String message) {
        try {
            Double amount = Double.parseDouble(message);
            System.err.println("You are paying: " + amount);
            rabbitTemplate.convertAndSend("p", "order.processed", "Paid amount: " + amount);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount received: " + message);
        }
    }
}
