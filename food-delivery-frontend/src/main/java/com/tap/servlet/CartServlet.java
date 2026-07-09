package com.tap.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.tap.DAOImpl.CartDAOImpl;
import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.CartItem;
import com.tap.Model.Menu;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class CartServlet
 */
@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
        res.setHeader("Access-Control-Allow-Credentials", "true");
        
        
		HttpSession session=req.getSession(false);
		if(session == null) {
		    res.getWriter().write("LOGIN_FIRST");
		    return;
		}
		User user=(User)session.getAttribute("user");
		
		CartDAOImpl dao=new CartDAOImpl();
		MenuDAOImpl menudao=new MenuDAOImpl();
		List<Cart>carts=dao.getCartByuserId(user.getUserId());
		System.out.println(carts);
		List<CartItem>cartItems=new ArrayList<>();
		for(Cart cart:carts) {
			Menu menu=menudao.getMenu(cart.getMenuId());
			CartItem item=new CartItem(cart.getCartId(),menu.getMenuId(),menu.getItemsName(),menu.getPrice(),cart.getQuantity(),menu.getImagePath());
			cartItems.add(item);
		}
		
		Gson gson=new Gson();
		String json=gson.toJson(cartItems);
		System.out.println(json);
		res.getWriter().write(json);
		
	}

	
	
}
