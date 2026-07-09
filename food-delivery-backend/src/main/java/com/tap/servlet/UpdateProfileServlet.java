package com.tap.servlet;

import java.io.IOException;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class UpdateProfileServlet
 */
@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Allow-Credentials", "true");

        HttpSession session = req.getSession(false);

        if (session == null) {
            res.getWriter().write("LOGIN");
            return;
        }

        User user = (User) session.getAttribute("user");


        String userName = req.getParameter("userName");
        String email = req.getParameter("email");
        String address = req.getParameter("address");


        user.setUserName(userName);
        user.setEmail(email);
        user.setAddress(address);


        UserDAOImpl dao = new UserDAOImpl();
        dao.updateUser(user);


        session.setAttribute("user", user);

        res.getWriter().write("SUCCESS");
	}

}
