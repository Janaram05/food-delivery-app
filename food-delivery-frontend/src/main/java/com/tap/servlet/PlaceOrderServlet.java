package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import com.tap.DAOImpl.CartDAOImpl;
import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.Menu;
import com.tap.Model.Order;
import com.tap.Model.OrderItem;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class PlaceOrderServlet
 */
@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
		res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
		res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
		res.setHeader("Access-Control-Allow-Credentials", "true");
		
		HttpSession session=req.getSession(false);
		User user =(User)session.getAttribute("user");

		
		CartDAOImpl cartDAO=new CartDAOImpl();
		MenuDAOImpl menuDAO=new MenuDAOImpl();
		OrderItemDAOImpl orderItem=new OrderItemDAOImpl();
		
		float total=0;
		List<Cart>cartList=cartDAO.getCartByuserId(user.getUserId());
		int restaurentId=menuDAO.getMenu(cartList.get(0).getMenuId()).getRestaurentID();
		
		for(Cart x: cartList) {
			Menu menu=menuDAO.getMenu(x.getMenuId());
			total+=menu.getPrice()*x.getQuantity();
			
			
		}
		
		
		Timestamp currentTime = new Timestamp(System.currentTimeMillis());
		String PaymentMethod=req.getParameter("paymentMethod");
		Order order = new Order(user.getUserId(),restaurentId,currentTime,total,"Delivered",PaymentMethod);
		
		OrderDAOImpl orederDAO=new OrderDAOImpl();
		int orderId=orederDAO.addOrder(order);


		
		for(Cart x: cartList) {
			Menu menuitem=menuDAO.getMenu(x.getMenuId());
			float itemPrice=menuitem.getPrice()*x.getQuantity();
			
			OrderItem item=new OrderItem(orderId,x.getMenuId(),x.getQuantity(),itemPrice);
			orderItem.addOrderItem(item);
		}
		cartDAO.clearCart(user.getUserId());
		res.getWriter().write("SUCCESS");
		
	}
	@Override
	protected void doOptions(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
	    res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
	    res.setHeader("Access-Control-Allow-Headers", "Content-Type");
	    res.setHeader("Access-Control-Allow-Credentials", "true");
	    res.setStatus(HttpServletResponse.SC_OK);
	}
	
}
