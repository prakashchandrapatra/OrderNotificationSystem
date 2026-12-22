package com.order.OrderNotificationSystem;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
public class OrderProducer {
private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {

	this.kafkaTemplate = kafkaTemplate;
}

public void sendOrderEvent(OrderEvent event) {
	kafkaTemplate.send(
			"order-placed",
			String.valueOf(event.getOrderId()),
			event
			);
	System.out.println("Order event sent to Kafka");
}
}
