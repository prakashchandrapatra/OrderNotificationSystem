package com.order.OrderNotificationSystem;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
private final JavaMailSender mailSender;

	public EmailService(JavaMailSender mailSender) {

	this.mailSender = mailSender;
}

	public void sendOrderConfirmation(OrderEvent event) {
		// TODO Auto-generated method stub
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(event.getCustomerEmail());
		message.setSubject("Your order is confirmed");
		message.setText(
				"Hello " + event.getCustomerName() + ",\n\n" +

            "Thank you for placing your order!\n\n" +

            "Order ID: " + event.getOrderId() + "\n" +

            "Product: " + event.getProductName() + "\n" +

            "Price: " + event.getPrice() + "\n\n" +

            "Your order is confirmed. " +
            "You can expect delivery within 15 days.\n\n" +

            "Thank you for shopping with us!"
				);
		mailSender.send(message);
		System.out.println("order confirmation email sent!");
	}



}
