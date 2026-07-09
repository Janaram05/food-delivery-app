package com.tap.servlet;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
        res.setHeader("Access-Control-Allow-Credentials", "true");
        
        String email=req.getParameter("email");
        String password=req.getParameter("password");
        
        UserDAOImpl dao=new UserDAOImpl();
        
       User user= dao.getUserByMail(email);
        
       if(user != null  && BCrypt.checkpw(password,user.getPassword())){
    	   		HttpSession session=req.getSession();
    	   		session.setAttribute("user", user);
    	   		
    	   	
    	   
    	   
    	   		res.getWriter().write("SUCCESS");    	   	
       }
       else {
    	   		res.getWriter().write("Failed");
       }
       
        
        
        
        
        
        
        
        
        
        
        
	}

}
