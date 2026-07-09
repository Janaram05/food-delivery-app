package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.Model.Order;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class OrdersServlet
 */
@WebServlet("/OrdersServlet")
public class OrdersServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
        res.setHeader("Access-Control-Allow-Credentials", "true");
	    
		 HttpSession session = req.getSession(false);

	        if(session == null){
	            res.getWriter().write("LOGIN");
	            return;
	        }

	        User user = (User)session.getAttribute("user");

	        OrderDAOImpl orderDAO = new OrderDAOImpl();

	        List<Order> orders =orderDAO.getOrderByUserId(user.getUserId());
	        
	        Gson gson = new Gson();

	        res.setContentType("application/json");

	        res.getWriter().write(gson.toJson(orders));
		
	}


}
