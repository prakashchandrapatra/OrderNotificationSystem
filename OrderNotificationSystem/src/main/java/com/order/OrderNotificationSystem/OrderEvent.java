package com.order.OrderNotificationSystem;

public class OrderEvent {

	private Long orderId;
	private String customerName;
	private String customerEmail;
	private String productName;
	private Double price;
	
	public OrderEvent() {
		
	}
	public OrderEvent(Long orderId, String customerName, String customerEmail, String productName, Double price) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.customerEmail = customerEmail;
		this.productName = productName;
		this.price = price;
	}
	
	
	public Long getOrderId() {
		return orderId;
	}
		public String getCustomerName() {
			return customerName;
		}
		public String getCustomerEmail() {
			return customerEmail;
		}
		public String getProductName() {
			return productName;
		}
		public Double getPrice() {
			return price;
		}
	
}
