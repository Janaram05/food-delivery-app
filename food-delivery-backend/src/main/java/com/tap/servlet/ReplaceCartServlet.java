package com.tap.servlet;

import java.io.IOException;

import com.tap.DAOImpl.CartDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class ReplaceCartServlet
 */
@WebServlet("/ReplaceCartServlet")
public class ReplaceCartServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		 	res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
	        res.setHeader("Access-Control-Allow-Credentials", "true");

	        HttpSession session = req.getSession(false);

	        if(session==null){
	            res.getWriter().write("LOGIN");
	            return;
	        }

	        User user=(User)session.getAttribute("user");

	        int menuId=Integer.parseInt(req.getParameter("menuId"));

	        CartDAOImpl cartDAO=new CartDAOImpl();

	        // Clear old cart
	        cartDAO.clearCart(user.getUserId());

	        // Add new item
	        Cart cart=new Cart(user.getUserId(),menuId,1);

	        cartDAO.addCart(cart);

	        res.getWriter().write("SUCCESS");
	}

}
