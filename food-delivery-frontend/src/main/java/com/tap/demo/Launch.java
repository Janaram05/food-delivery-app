package com.tap.demo;

import java.util.Scanner;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

public class Launch {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
//		
//		System.out.println("Enter the res name:");	
//		String Name=scan.next();
//		
//		System.out.println("Enter the res CuisineType :");	
//		String CuisineType=scan.next();
//		
//		System.out.println("Enter the res DeliveryTime:");	
//		int DeliveryTime=scan.nextInt();
//		
//		System.out.println("Enter the res address:");	
//		String Address=scan.next();
//		
//		
//		System.out.println("Enter the  AdminUserId:");
//		scan.nextLine();
//		int AdminUserId=scan.nextInt();
//		
//		System.out.println("Enter the  Rating:");	
//		double Rating=scan.nextDouble();
//		
//		System.out.println("Enter the  IsActive:");	
//		int IsActive=scan.nextInt();
//		
//		Restaurent r=new Restaurent(Name,CuisineType,DeliveryTime,Address,AdminUserId,Rating,IsActive);
//		
//		UserDAOImpl userDAO=new UserDAOImpl();
//		userDAO.addUSer(u);
		
//		System.out.println(userDAO.getUser(1));
		
//		User u=userDAO.getUser(2);
//		u.setAddress("HSR LAYOUT");
//		
//		userDAO.updateUser(u);
//		System.out.println("User is updated");
//		
//		userDAO.deleteUser(1);8-
		
//		List<User>allUser=userDAO.getAllUser();	
//		for(User u:allUser) {
//			System.out.println(u);
//		}
		
//		RestaurentDAOImpl res=new RestaurentDAOImpl();
//		res.addRestaurent(r);
		
//		System.out.println(res.getRestaurent(1));
//		res.deleteRestaurent(2);
		
//		Restaurent r=res.getRestaurent(1);
//		r.setRating(3.2);
//		r.setIsActive(1);
//		res.updateRestaurent(r);
		

//		List<Restaurent>allres=res.getAllRestaurent();	
//		for(Restaurent r:allres) {
//			System.out.println(r);
//		}
//		
//		MenuDAOImpl res=new MenuDAOImpl();
//		
//		System.out.println("Enter the resId");	
//		int RestaurentId=scan.nextInt();
//		
//		System.out.println("Enter the item name");	
//		String itemsName=scan.next();
//		
//		System.out.println("Enter the  Description:");	
//		String Description=scan.next();
//		
//		scan.nextLine();
//		System.out.println("Enter the  price:");	
//		float price=scan.nextFloat();
//		
//		System.out.println("Enter the  IsAvailable:");	
//		int IsAvailable =scan.nextInt();
//		
//		System.out.println("Enter the  category:");	
//		String category=scan.next();
		
//		Menu m=new Menu(RestaurentId,itemsName,Description,price,IsAvailable,category);
		MenuDAOImpl DAO=new MenuDAOImpl();
//		DAO.addMenu(m);
//		System.out.println(DAO.getMenu(1));
//		Menu me=null;
//		me=(DAO.getMenu(1));
//		System.out.println(me);
//		me.setPrice(149);
//		me.setDescription("saltAndsweet");
//		DAO.updateMenu(me);
//		System.out.println(DAO.getMenu(1));
		DAO.deleteMenu(1);
		
	}

}
