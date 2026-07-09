package com.tap.servlet;

import com.google.gson.Gson;
import java.util.List;
import com.tap.DAOImpl.RestaurentDAOImpl;
import com.tap.Model.Restaurent;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/callRestaurentServlet")
public class RestaurentServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res){
		try {
			res.setContentType("application/json");
            res.setHeader("Access-Control-Allow-Origin", "*");
            
			RestaurentDAOImpl dao = new RestaurentDAOImpl();

            List<Restaurent> restaurants =
                    dao.getAllRestaurent();

            Gson gson = new Gson();

            String json = gson.toJson(restaurants);

            res.setContentType("application/json");

            res.getWriter().write(json);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
	}
}
