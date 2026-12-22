package com.order.OrderNotificationSystem;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
private final EmailService emailService;

public OrderConsumer(EmailService emailService) {
	
	this.emailService = emailService;
}

@KafkaListener(
topics = "order-placed" ,
groupId = "notification-group"
		)
public void consumeOrderEvent(OrderEvent event) {
	System.out.println("Recevied order event from kafka");
	System.out.println("Order ID: " + event.getOrderId());
	emailService.sendOrderConfirmation(event);
}


}
