package com.tap.DAO;

import java.util.List;

import com.tap.Model.OrderItem;

public interface OrderItemDAO {

	void addOrderItem(OrderItem o);

	OrderItem getOrderItem(int orderItemId);

	void deleteOrderItem(int orderItemId);

	void updateOrderItem(OrderItem o);

	List<OrderItem> getAllOrderItem();
	
	List<OrderItem> getItemsByOrderId(int orderId);
	
}
