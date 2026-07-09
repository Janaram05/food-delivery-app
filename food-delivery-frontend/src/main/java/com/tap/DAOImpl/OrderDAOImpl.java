package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.Model.Order;
import com.tap.Model.OrderItem;
import com.tap.Model.Restaurent;
import com.tap.utility.DBConnection;

public class OrderDAOImpl implements OrderDAO {
	private static final String INSERT_QRY="INSERT INTO orders (userId,RestaurentId,orderDate,totalAmount,status,paymentMethod)"
			+" values(?,?,?,?,?,?)";
	private static final String SELECT_QRY="SELECT * FROM orders  where orderId=?";
	
	private static final String UPDATE_QRY="UPDATE orders SET userId=?,RestaurentId=?,orderDate=?,totalAmount=?,status=?,paymentMethod=? where orderId=?";
	
	private static final String DELETE_QRY="DELETE FROM orders where orderId=?";
	
	private static final String ALL_QRY="SELECT * FROM orders";
	private static final String USER_ORDER_QRY = "SELECT * FROM orders WHERE userId=? ORDER BY orderDate DESC";
	
	
	
	@Override
	public int addOrder(Order item) {
		Connection con=DBConnection.getConnection();
		

		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QRY,Statement.RETURN_GENERATED_KEYS);
			
			pstmt.setInt(1, item.getUserId());
			pstmt.setInt(2, item.getRestaurentId());
			pstmt.setTimestamp(3, item.getOrderDate());
			pstmt.setFloat(4, item.getTotalAmount());
			pstmt.setString(5, item.getStatus());
			pstmt.setString(6, item.getPaymentMethod());
		
			
			pstmt.executeUpdate();
			
			ResultSet rs=pstmt.getGeneratedKeys();
			
			if (rs.next()) {

			    int orderId = rs.getInt(1);

			    return orderId;

			}
			
		} 
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return -1;
	}

	@Override
	public Order getOrder(int orderId) {
		Connection con=DBConnection.getConnection();
		Order o=null;
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QRY);
			pstmt.setInt(1,orderId);
			ResultSet res=pstmt.executeQuery();
			if(res.next()) {
				int order_id=res.getInt("orderId");
				int user_id=res.getInt("userId");
				int restaurent_id=res.getInt("RestaurentId");
				Timestamp order_Date=res.getTimestamp("OrderDate");
				float totalAmount=res.getFloat("totalAmount");
				String status=res.getString("status");
				String paymentMethod =res.getString("paymentMethod");

				o=new Order(order_id,user_id,restaurent_id,order_Date,totalAmount,status,paymentMethod);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return o;
	}

	@Override
	public void deleteOrder(int orderId) {
		// TODO Auto-generated method stub
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(DELETE_QRY);
			
			pstmt.setInt(1, orderId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateOrder(Order o) {
		// TODO Auto-generated method stub
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QRY);
			
			pstmt.setInt(1, o.getUserId());
			pstmt.setInt(2, o.getRestaurentId());
			pstmt.setTimestamp(3, o.getOrderDate());
			pstmt.setFloat(4,o.getTotalAmount());
			pstmt.setString(5, o.getStatus());
			pstmt.setString(6, o.getPaymentMethod());
			pstmt.setInt(7,o.getOrderId());
			
			pstmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Order> getAllOrder() {
		Connection con=DBConnection.getConnection();
		List<Order> lis=new ArrayList<Order>();
		try {
			Statement stmt=con.createStatement();
			ResultSet res=stmt.executeQuery(ALL_QRY);
			while(res.next()) {
				int order_id=res.getInt("orderId");
				int user_id=res.getInt("userId");
				int restaurent_id=res.getInt("RestaurentId");
				Timestamp order_Date=res.getTimestamp("OrderDate");
				float totalAmount=res.getFloat("totalAmount");
				String status=res.getString("status");
				String paymentMethod =res.getString("paymentMethod");

				Order o=new Order(order_id,user_id,restaurent_id,order_Date,totalAmount,status,paymentMethod);
				lis.add(o);
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lis;
	}

	@Override
	public List<Order> getOrderByUserId(int userId) {
		Connection con = DBConnection.getConnection();

	    List<Order> orders = new ArrayList<>();

	    try {

	        PreparedStatement pstmt =
	                con.prepareStatement(USER_ORDER_QRY);

	        pstmt.setInt(1, userId);

	        ResultSet res = pstmt.executeQuery();

	        while (res.next()) {

	            Order order = new Order(

	                    res.getInt("orderId"),
	                    res.getInt("userId"),
	                    res.getInt("RestaurentId"),
	                    res.getTimestamp("orderDate"),
	                    res.getFloat("totalAmount"),
	                    res.getString("status"),
	                    res.getString("paymentMethod")

	            );

	            orders.add(order);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return orders;
	}

}
