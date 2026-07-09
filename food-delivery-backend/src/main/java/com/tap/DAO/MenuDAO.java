package com.tap.DAO;

import java.util.List;

import com.tap.Model.Menu;

public interface MenuDAO {
	void addMenu(Menu m);
	Menu getMenu(int menuId);
	void updateMenu(Menu m);
	void deleteMenu(int MenuId);
	List<Menu> getAllMenu();
	List<Menu>getMenuByRestaurent(int RestaurentId);
	
}
