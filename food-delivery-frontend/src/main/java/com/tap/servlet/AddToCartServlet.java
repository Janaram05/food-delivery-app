package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.CartDAOImpl;
import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.Menu;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class AddToCartServlet
 */
@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {
	
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
        res.setHeader("Access-Control-Allow-Credentials", "true");
        
		HttpSession session=req.getSession(false);
		
		if(session ==null) {
			res.getWriter().write("Please Login First");	
			
			return;
		}
		
		User user=(User)session.getAttribute("user");
		
		int userId=user.getUserId();
		
		int menuId=Integer.parseInt(req.getParameter("menuId"));
		
	

	    
	    CartDAOImpl dao=new CartDAOImpl();
	    MenuDAOImpl daomenu=new MenuDAOImpl();
	    
	    Menu c_menu=daomenu.getMenu(menuId);
	    int c_res_id=c_menu.getRestaurentID();
	    List<Cart>carts=dao.getCartByuserId(userId);
	    
	    if(!carts.isEmpty()) {
	    		Cart firstCart=carts.get(0);
	    		Menu firstMenu=daomenu.getMenu(firstCart.getMenuId());
	    		int fir_res_id=firstMenu.getRestaurentID();
	    		
	    		if(fir_res_id!=c_res_id) {
	    			res.getWriter().write("DIFFERENT RESTAURENT");
	    			return;
	    		}
	    }
	    
	    Cart existingCart=dao.getCartItem(userId, menuId);
	    
	    
	    if(existingCart !=null) {
	    		
	    		int newQty=existingCart.getQuantity()+1;
	    		
	    		dao.updateQuantity(existingCart.getCartId(),newQty);
	    }
	    else {
	    		Cart cart=new Cart(userId,menuId,1);
	    		
	    		dao.addCart(cart);
	    		
	    }
	    
	    
	   
	    res.getWriter().write("ADDED");
		
	}

}
