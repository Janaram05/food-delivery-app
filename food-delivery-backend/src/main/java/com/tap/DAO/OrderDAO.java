package com.tap.DAO;

import java.util.List;

import com.tap.Model.Order;

public interface OrderDAO {
	int addOrder(Order o);
	Order getOrder(int orderId);
	void deleteOrder(int orderId);
	void updateOrder(Order o);
	List<Order> getAllOrder();
	List<Order>getOrderByUserId(int userId);

}
