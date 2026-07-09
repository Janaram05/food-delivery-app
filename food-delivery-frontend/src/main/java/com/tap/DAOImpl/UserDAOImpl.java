package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.userDAO;
import com.tap.Model.User;
import com.tap.utility.DBConnection;

public class UserDAOImpl implements userDAO{
	private static final String INSERT_QRY="INSERT INTO  user(userName,password,email,address,role,createdate,lastlogindate)"
			+ " values(?,?,?,?,?,?,?)";
	
	private static final String SELECT_QRY="SELECT * FROM user  where userid=?";
	
	private static final String UPDATE_QRY="UPDATE user SET userName=?,password=?,email=?,address=?,lastlogindate=? where userId=?";
	
	private static final String DELETE_QRY="DELETE FROM user where userId=?";
	
	private static final String ALL_QRY="SELECT * FROM user";
	
	private static final String GET_MAIL="SELECT * FROM user WHERE email=?";
	
	
	
	@Override
	public void addUser(User user){
		  
		Connection con=DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QRY);
			
			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getRole());
			pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			
//			System.out.println("Before executeUpdate()");
			int rows = pstmt.executeUpdate();
//			System.out.println("Rows Inserted = " + rows);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			  System.out.println("SQL ERROR OCCURRED");
		}
		
	}

	@Override
	public User getUser(int userId) {
		Connection con=DBConnection.getConnection();
		User user=null;
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QRY);
			pstmt.setInt(1,userId);
			ResultSet res=pstmt.executeQuery();
			if(res.next()) {
				int id=res.getInt("userId");
				String userName=res.getString("UserName");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp createdate=res.getTimestamp("createdate");
				Timestamp lastlogindate=res.getTimestamp("lastlogindate");

				user=new User(id,userName,password,email,address,role,createdate,lastlogindate);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return user;
	}

	@Override
	public void deleteUser(int userId) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(DELETE_QRY);
			
			pstmt.setInt(1, userId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void updateUser(User user) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QRY);
			
			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword	());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			pstmt.setInt(6, user.getUserId());
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<User> getAllUser() {
		Connection con=DBConnection.getConnection();
		List<User> lis=new ArrayList<User>();
		try {
			Statement stmt=con.createStatement();
			ResultSet res=stmt.executeQuery(ALL_QRY);
			while(res.next()) {
				int id=res.getInt("userId");
				String userName=res.getString("UserName");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp createdate=res.getTimestamp("createdate");
				Timestamp lastlogindate=res.getTimestamp("lastlogindate");

				User user=new User(id,userName,password,email,address,role,createdate,lastlogindate);
				lis.add(user);
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lis;
	}
	
	@Override
	public User getUserByMail(String mail) {
		Connection con=DBConnection.getConnection();
		User user=null;
		try {
			 PreparedStatement pstmt =con.prepareStatement(GET_MAIL);

		     pstmt.setString(1, mail);
		     ResultSet res=pstmt.executeQuery();
			
			if(res.next()) {
				int id=res.getInt("userId");
				String userName=res.getString("UserName");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp createdate=res.getTimestamp("createdate");
				Timestamp lastlogindate=res.getTimestamp("lastlogindate");

				user=new User(id,userName,password,email,address,role,createdate,lastlogindate);
				
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}
	
}
