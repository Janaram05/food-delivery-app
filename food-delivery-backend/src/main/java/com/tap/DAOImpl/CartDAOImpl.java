package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.CartDAO;
import com.tap.Model.Cart;
import com.tap.utility.DBConnection;

public class CartDAOImpl implements CartDAO {
	private static final String INSERT_QRY="INSERT INTO cart (userId,menuId,quantity) values(?,?,?)";
	private static final String GET_CART="SELECT * FROM cart WHERE userId=? AND menuId=?";
	private static final String UPDATE_QTY="UPDATE cart SET quantity=? WHERE cartId=?";
	private static final String GET_CARTS="SELECT * FROM cart WHERE userId=?";
	private static final String DEL_CART="DELETE  FROM CART WHERE cartId=? ";
	private static final String CLR_CART="DELETE FROM CART WHERE userId=?";
	@Override
	public void addCart(Cart cart) {
		Connection con=DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QRY);
			
			pstmt.setInt(1, cart.getUserId());
			pstmt.setInt(2, cart.getMenuId());
			pstmt.setInt(3, cart.getQuantity());
			
			int rows=pstmt.executeUpdate();
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	@Override
	public Cart getCartItem(int userId, int menuId) {
		Connection con=DBConnection.getConnection();
		Cart cart=null;
		try {
			PreparedStatement pstmt=con.prepareStatement(GET_CART);
			
			pstmt.setInt(1, userId);
			pstmt.setInt(2, menuId);
			
			ResultSet res=pstmt.executeQuery();
			
			if(res.next()) {
				cart=new Cart();
				
				cart.setCartId(res.getInt("cartId"));
				cart.setUserId(res.getInt("userId"));
				cart.setMenuId(res.getInt("menuId"));
				cart.setQuantity(res.getInt("quantity"));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return cart;
	
	}
	@Override
	public void updateQuantity(int cartId, int quantity) {
		Connection con =DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QTY);
			
			pstmt.setInt(1, quantity);
			pstmt.setInt(2, cartId);
			
			pstmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	@Override
	public List<Cart> getCartByuserId(int userId) {
		Connection con =DBConnection.getConnection();
		
		List<Cart> lis=new ArrayList<>();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(GET_CARTS);
			
			pstmt.setInt(1, userId);
			
			ResultSet res=pstmt.executeQuery();
			
			while(res.next()) {
				Cart cart=new Cart();
				
				cart.setCartId(res.getInt("cartId"));
				cart.setUserId(res.getInt("userId"));
				cart.setMenuId(res.getInt("menuId"));
				cart.setQuantity(res.getInt("quantity"));
				
				lis.add(cart);
				
			}
			
		} 
		
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lis;
		
	}
	@Override
	public void deleteCart(int cartId) {
		Connection con = DBConnection.getConnection();

	    try {

	        PreparedStatement pstmt =
	                con.prepareStatement(DEL_CART);

	        pstmt.setInt(1, cartId);

	        int rows = pstmt.executeUpdate();

	        

	    }
	    catch(Exception e) {
	        e.printStackTrace();
	    }
		
	}
	@Override
	public void clearCart(int userId) {
		 Connection con = DBConnection.getConnection();

		    try {

		        PreparedStatement pstmt =con.prepareStatement(CLR_CART);

		        pstmt.setInt(1, userId);

		        pstmt.executeUpdate();
		    }
		    catch(Exception e) {
		    		e.printStackTrace();		    }
		
	}
	

}
