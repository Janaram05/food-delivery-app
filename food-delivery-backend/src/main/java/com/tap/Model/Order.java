package com.tap.Model;

import java.sql.Timestamp;

public class Order {
	int orderId;
	int userId;
	int RestaurentId;
	Timestamp orderDate;
	float totalAmount;
	String status;
	String paymentMethod;
	public Order(int userId, int restaurentId, Timestamp orderDate, float totalAmount, String status,
			String paymentMethod) {
		super();
		this.userId = userId;
		RestaurentId = restaurentId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMethod = paymentMethod;
	}
	public Order(int order_id, int user_id, int restaurent_id, Timestamp order_Date, float totalAmount2, String status2,
			String paymentMethod2) {
		// TODO Auto-generated constructor stub
		this.orderId=order_id;
		this.userId = user_id;
		RestaurentId = restaurent_id;
		this.orderDate = order_Date;
		this.totalAmount = totalAmount2;
		this.status = status2;
		this.paymentMethod = paymentMethod2;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getRestaurentId() {
		return RestaurentId;
	}
	public void setRestaurentId(int restaurentId) {
		RestaurentId = restaurentId;
	}
	public Timestamp getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}
	public float getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", userId=" + userId + ", RestaurentId=" + RestaurentId + ", orderDate="
				+ orderDate + ", totalAmount=" + totalAmount + ", status=" + status + ", paymentMethod=" + paymentMethod
				+ "]";
	}
	
}
