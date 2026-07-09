package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.Model.Menu;
import com.tap.Model.Restaurent;
import com.tap.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {
	private static final String INSERT_QRY="INSERT INTO menu (RestaurentID,itemsName,Description,price,isAvailable,categroy,ImagePath)"
			+" values(?,?,?,?,?,?,?)";
	private static final String SELECT_QRY="SELECT * FROM menu  where MenuId=?";
	
	private static final String UPDATE_QRY="UPDATE menu SET RestaurentID=?,itemsName=?,Description=?,price=?,isAvailable=?,categroy=? where MenuId=?";
	
	private static final String DELETE_QRY="DELETE FROM menu where MenuId=?";
	
	private static final String ALL_QRY="SELECT * FROM menu";
	private static final String GET_MENUBY_ID="SELECT * FROM menu WHERE RestaurentID=?";
	@Override
	public void addMenu(Menu m) {
		
		Connection con=DBConnection.getConnection();
		

		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QRY);
			
			
			pstmt.setInt(1, m.getRestaurentID());
			pstmt.setString(2, m.getItemsName());
			pstmt.setString(3, m.getDescription());
			pstmt.setFloat(4,m.getPrice() );
			pstmt.setInt(5, m.getIsAvailable());
			pstmt.setString(6,m.getCategroy());
			
			pstmt.execute();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public Menu getMenu(int menuId) {
		Connection con=DBConnection.getConnection();
		Menu m=null;
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QRY);
			pstmt.setInt(1,menuId);
			ResultSet res=pstmt.executeQuery();
			if(res.next()) {
				int id=res.getInt("menuId");
				int RestaurentId=res.getInt("RestaurentID");
				String itemsName=res.getString("itemsName");
				String Description=res.getString("Description");
				float price=res.getFloat("price");
				int isAvailable=res.getInt("isAvailable");
				String categroy=res.getString("categroy");
				String ImagePath=res.getString("ImagePath");
				

				m=new Menu(id,RestaurentId,itemsName,Description,price,isAvailable,categroy,ImagePath);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return m;
	}

	@Override
	public void updateMenu(Menu m) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QRY);
			
			pstmt.setInt(1, m.getRestaurentID());
			pstmt.setString(2, m.getItemsName());
			pstmt.setString(3,m.getDescription());
			pstmt.setFloat(4,m.getPrice());
			pstmt.setInt(5, m.getIsAvailable());
			pstmt.setString(6, m.getCategroy());
			pstmt.setInt(7, m.getMenuId());
			
			int row=pstmt.executeUpdate();
			System.out.println(row +"Rows affect");
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMenu(int MenuId) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(DELETE_QRY);
			
			pstmt.setInt(1, MenuId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Menu> getAllMenu() {
		Connection con=DBConnection.getConnection();
		List<Menu> lis=new ArrayList<Menu>();
		try {
			Statement stmt=con.createStatement();
			ResultSet res=stmt.executeQuery(ALL_QRY);
			while(res.next()) {
				int id=res.getInt("menuId");
				int RestaurentId=res.getInt("RestaurentID");
				String itemsName=res.getString("itemsName");
				String Description=res.getString("Description");
				float price=res.getFloat("price");
				int isAvailable=res.getInt("isAvailable");
				String categroy=res.getString("categroy");
				String ImagePath=res.getString("ImagePath");
				

				Menu m=new Menu(id,RestaurentId,itemsName,Description,price,isAvailable,categroy,ImagePath);
				lis.add(m);
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lis;
	}
	
	@Override
	public List<Menu> getMenuByRestaurent(int ResId){
		Connection con=DBConnection.getConnection();	
		List<Menu> lis=new ArrayList<>();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(GET_MENUBY_ID);
			pstmt.setInt(1,ResId);
			ResultSet res=pstmt.executeQuery();
			
			while(res.next()) {
				int id=res.getInt("menuId");
				int RestaurentId=res.getInt("RestaurentID");
				String itemsName=res.getString("itemsName");
				String Description=res.getString("Description");
				float price=res.getFloat("price");
				int isAvailable=res.getInt("isAvailable");
				String categroy=res.getString("categroy");
				String ImagePath=res.getString("ImagePath");
				

				Menu m=new Menu(id,RestaurentId,itemsName,Description,price,isAvailable,categroy,ImagePath);
				lis.add(m);
			}
			
			
		}
		catch(SQLException e){
			e.printStackTrace();
		}
		
		return lis;
	}
	

}
