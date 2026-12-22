package com.order.OrderNotificationSystem;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
private final OrderRepository orderRepository;
private final OrderProducer orderProducer;
public OrderService(OrderRepository orderRepository, com.order.OrderNotificationSystem.OrderProducer orderProducer) {
	
	this.orderRepository = orderRepository;
	this.orderProducer = orderProducer;
}

public Order placeOrder(Order order) {
	order.setStatus("CONFIRMED");
	Order savedOrder = orderRepository.save(order);
	
	OrderEvent event =  new OrderEvent(
			savedOrder.getId(),
			savedOrder.getCustomerName(),
			savedOrder.getCustomerEmail(),
			savedOrder.getProductName(),
			savedOrder.getPrice()
			);
	orderProducer.sendOrderEvent(event);
	return savedOrder;
}

}
