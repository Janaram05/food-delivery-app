package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int restaurentId = Integer.parseInt(req.getParameter("restaurentId"));

		res.setContentType("application/json");
        res.setHeader("Access-Control-Allow-Origin", "*");
        
		MenuDAOImpl menu= new MenuDAOImpl();
		List<Menu> menus=menu.getMenuByRestaurent(restaurentId);
		
		 Gson gson = new Gson();

         String json = gson.toJson(menus);

         res.setContentType("application/json");

         res.getWriter().write(json);
		
	}


	
	

}
