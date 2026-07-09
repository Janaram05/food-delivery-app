package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderItemDAO;
import com.tap.Model.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {
	private static final String INSERT_QRY="INSERT INTO orderitem (orderId,menuId,quantity,itemtotal)"
			+" values(?,?,?,?)";
	private static final String SELECT_QRY="SELECT * FROM orderitem  where orderItemId=?";
	
	private static final String UPDATE_QRY="UPDATE orderitem SET orderId=?,menuId=?,quantity=?,itemtotal=? where orderItemId=?";
	
	private static final String DELETE_QRY="DELETE FROM orderItem where orderItemId=?";
	
	private static final String ALL_QRY="SELECT * FROM orderitem";
	private static final String ORDER_ITEMS_QRY ="SELECT oi.*,m.itemsName,m.imagePath,m.price FROM orderitem oi JOIN menu m ON oi.menuId=m.menuId WHERE oi.orderId=?";
	
	
	
	@Override
	public void addOrderItem(OrderItem o) {
		Connection con=DBConnection.getConnection();
		

		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QRY);
			
			pstmt.setInt(1, o.getOrderId());
			pstmt.setInt(2, o.getMenuId());
			pstmt.setInt(3, o.getQuantity());
			pstmt.setFloat(4, o.getItemtotal());
			
		
			
			pstmt.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public OrderItem getOrderItem(int orderItemId) {
		Connection con=DBConnection.getConnection();
		OrderItem o=null;
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QRY);
			pstmt.setInt(1,orderItemId);
			ResultSet res=pstmt.executeQuery();
			if(res.next()) {
				int order_Item_id=res.getInt("orderItemId");
				int order_id=res.getInt("orderId");
				int menu_id=res.getInt("menuId");
				int quatity=res.getInt("quantity");
				float itemtotal=res.getFloat("itemtotal");
				
				o=new OrderItem(order_Item_id,order_id,menu_id,quatity,itemtotal);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return o;
	}

	@Override
	public void deleteOrderItem(int orderItemId) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(DELETE_QRY);
			
			pstmt.setInt(1, orderItemId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateOrderItem(OrderItem o) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QRY);
			
			pstmt.setInt(1, o.getOrderId());
			pstmt.setInt(2, o.getMenuId());
			pstmt.setInt(3, o.getQuantity());
			pstmt.setFloat(4,o.getItemtotal());
			
			pstmt.setInt(5,o.getOrderItemId());
			
			pstmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<OrderItem> getAllOrderItem() {
		Connection con=DBConnection.getConnection();
		List<OrderItem> lis=new ArrayList<OrderItem>();
		try {
			Statement stmt=con.createStatement();
			ResultSet res=stmt.executeQuery(ALL_QRY);
			while(res.next()) {
				int order_Item_id=res.getInt("orderItemId");
				int order_id=res.getInt("orderId");
				int menu_id=res.getInt("menuId");
				int quatity=res.getInt("quantity");
				float itemtotal=res.getFloat("itemtotal");
				
				OrderItem o=new OrderItem(order_Item_id,order_id,menu_id,quatity,itemtotal);
				lis.add(o);
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lis;
	}

	@Override
	public List<OrderItem> getItemsByOrderId(int orderId) {

	    Connection con = DBConnection.getConnection();

	    List<OrderItem> items = new ArrayList<>();

	    try {

	        PreparedStatement pstmt =
	                con.prepareStatement(ORDER_ITEMS_QRY);

	        pstmt.setInt(1, orderId);

	        ResultSet res = pstmt.executeQuery();

	        while (res.next()) {

	            OrderItem item = new OrderItem(

	                    res.getInt("orderItemId"),
	                    res.getInt("orderId"),
	                    res.getInt("menuId"),
	                    res.getInt("quantity"),
	                    res.getFloat("itemtotal"),
	                    res.getString("itemsName"),
	                    res.getString("imagePath"),
	                    res.getFloat("price")

	            );

	            items.add(item);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return items;
	}
}
