package com.tap.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;
import jakarta.servlet.annotation.MultipartConfig;
/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
@MultipartConfig
public class RegisterServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
        res.setHeader("Access-Control-Allow-Credentials", "true");
		
		String name=req.getParameter("userName");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String address=req.getParameter("address");
		
		System.out.println("userName = " + name);
		System.out.println("email = " + email);
		System.out.println("password = " + password);
		System.out.println("address = " + address);
		
		
		String hashPass=BCrypt.hashpw(password,BCrypt.gensalt());
		
		User user=new User(name,hashPass,email,address,"coustomer");
		
		UserDAOImpl dao=new UserDAOImpl();
		User existingUser=dao.getUserByMail(email);
		
		if(existingUser !=null) {
			res.getWriter().write("Email_Already_Exists");
			return;
		}
		dao.addUser(user);

		res.getWriter().write("SUCCESS");
		
	}

}
