package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurentDAO;
import com.tap.Model.Restaurent;
import com.tap.Model.User;
import com.tap.utility.DBConnection;

public class RestaurentDAOImpl implements RestaurentDAO {
	private static final String INSERT_QRY="INSERT INTO restaurent (Name,CuisineType,DeliveryTime,Address,AdminUserId,Rating,IsActive,ImagePath)"
			+" values(?,?,?,?,?,?,?,?)";
	private static final String SELECT_QRY="SELECT * FROM restaurent  where RestaurentId=?";
	
	private static final String UPDATE_QRY="UPDATE restaurent SET Name=?,CuisineType=?,DeliveryTime=?,Address=?,Rating=?,IsActive=? where RestaurentId=?";
	
	private static final String DELETE_QRY="DELETE FROM restaurent where RestaurentId=?";
	
	private static final String ALL_QRY="SELECT * FROM restaurent";
	
	
	@Override
	public void addRestaurent(Restaurent r) {
		Connection con=DBConnection.getConnection();
		

		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QRY);
			
			pstmt.setString(1, r.getName());
			pstmt.setString(2, r.getCuisineType());
			pstmt.setInt(3, r.getDeliveryTime());
			pstmt.setString(4, r.getAddress());
			pstmt.setInt(5, r.getAdminUserId());
			pstmt.setDouble(6, r.getRating());
			pstmt.setInt(7,r.getIsActive());
			
			pstmt.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public Restaurent getRestaurent(int RestaurentId) {
		Connection con=DBConnection.getConnection();
		Restaurent r=null;
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QRY);
			pstmt.setInt(1,RestaurentId);
			ResultSet res=pstmt.executeQuery();
			if(res.next()) {
				int id=res.getInt("RestaurentId");
				String Name=res.getString("Name");
				String CuisineType=res.getString("CuisineType");
				int DeliveryTime=res.getInt("DeliveryTime");
				String Address=res.getString("Address");
				int AdminUserId=res.getInt("AdminUserId");
				double Rating=res.getDouble("Rating");
				int IsActive =res.getInt("IsActive");
				String ImagePath=res.getString("ImagePath");

				r=new Restaurent(id,Name,CuisineType,DeliveryTime,Address,AdminUserId,Rating,IsActive,ImagePath);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return r;
	}

	@Override
	public void deleteRestaurent(int RestaurentId) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(DELETE_QRY);
			
			pstmt.setInt(1, RestaurentId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateRestaurent(Restaurent r) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QRY);
			
			pstmt.setString(1, r.getName());
			pstmt.setString(2, r.getCuisineType());
			pstmt.setInt(3, r.getDeliveryTime());
			pstmt.setString(4,r.getAddress());
			pstmt.setDouble(5, r.getRating());
			pstmt.setInt(6, r.getIsActive());
			pstmt.setInt(7,r.getRestaurentId());
			
			pstmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Restaurent> getAllRestaurent() {
		Connection con=DBConnection.getConnection();
		List<Restaurent> lis=new ArrayList<Restaurent>();
		try {
			Statement stmt=con.createStatement();
			ResultSet res=stmt.executeQuery(ALL_QRY);
			while(res.next()) {
				int id=res.getInt("RestaurentID");
				String Name=res.getString("Name");
				String CuisineType=res.getString("CuisineType");
				int DeliveryTime=res.getInt("DeliveryTime");
				String Address=res.getString("Address");
				int AdminUserId=res.getInt("AdminUserId");
				double Rating=res.getDouble("Rating");
				int IsActive=res.getInt("IsActive");
				String ImagePath=res.getString("ImagePath");
				Restaurent r=new Restaurent(id,Name,CuisineType,DeliveryTime,Address,AdminUserId,Rating,IsActive,ImagePath);
				lis.add(r);
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lis;
	}
	
}
