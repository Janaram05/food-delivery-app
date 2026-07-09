package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.Model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class GetOrderItemsServlet
 */
@WebServlet("/GetOrderItemsServlet")
public class GetOrderItemsServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
        res.setHeader("Access-Control-Allow-Credentials", "true");

	        int orderId = Integer.parseInt(req.getParameter("orderId"));

	        OrderItemDAOImpl dao = new OrderItemDAOImpl();

	        List<OrderItem> items = dao.getItemsByOrderId(orderId);

	        Gson gson = new Gson();

	        res.setContentType("application/json");

	        res.getWriter().write(gson.toJson(items));
		
		
		
		
	}

	

}
