package com.order.example.orderservice.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.order.example.orderservice.modal.Order;

@Service
public class OrderProducer {
	
	 private final RabbitTemplate rabbitTemplate;

	    public OrderProducer(RabbitTemplate rabbitTemplate) {
	        this.rabbitTemplate = rabbitTemplate;
	    }

	    public void sendOrder(Order order) {
	        rabbitTemplate.convertAndSend("orders.exchange", "orders.key", order);
	    }

}
