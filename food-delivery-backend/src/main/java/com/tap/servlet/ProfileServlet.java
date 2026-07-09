package com.tap.servlet;

import java.io.IOException;

import com.google.gson.Gson;
import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class ProfileServlet
 */
@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		 res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
	        res.setHeader("Access-Control-Allow-Credentials", "true");

	        HttpSession session = req.getSession(false);

	        if(session==null){
	            res.getWriter().write("LOGIN");
	            return;
	        }

	        User user=(User)session.getAttribute("user");

	        UserDAOImpl dao=new UserDAOImpl();

	        User profile=dao.getUser(user.getUserId());

	        Gson gson=new Gson();

	        String json=gson.toJson(profile);

	        res.getWriter().write(json);
	}

	

}
