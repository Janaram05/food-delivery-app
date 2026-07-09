package com.tap.Model;

public class Menu {
	int menuId;
	int RestaurentID;
	String itemsName;
	String Description;
	float price;
	int isAvailable;
	String categroy;
	String ImagePath;
	public Menu(int restaurentID, String itemsName, String description, float price, int isAvailable, String categroy,String ImagePath) {
		super();
		RestaurentID = restaurentID;
		this.itemsName = itemsName;
		Description = description;
		this.price = price;
		this.isAvailable = isAvailable;
		this.categroy = categroy;
		this.ImagePath=ImagePath;
	}
	public Menu(int restaurentId2, String itemsName2, int description2, float price2, int isAvailable2,
			String category) {
		// TODO Auto-generated constructor stub
		
	}
	public Menu(int id, int restaurentId2, String itemsName2, String description2, float price2, int isAvailable2,
			String categroy2, String ImagePath) {
		this.menuId=id;
		RestaurentID = restaurentId2;
		this.itemsName = itemsName2;
		Description = description2;
		this.price = price2;
		this.isAvailable = isAvailable2;
		this.categroy = categroy2;
		this.ImagePath=ImagePath;
	}
	public int getMenuId() {
		return menuId;
	}
	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}
	public int getRestaurentID() {
		return RestaurentID;
	}
	public void setRestaurentID(int restaurentID) {
		RestaurentID = restaurentID;
	}
	public String getItemsName() {
		return itemsName;
	}
	public void setItemsName(String itemsName) {
		this.itemsName = itemsName;
	}
	public String getDescription() {
		return Description;
	}
	public void setDescription(String description) {
		Description = description;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public int getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(int isAvailable) {
		this.isAvailable = isAvailable;
	}
	public String getCategroy() {
		return categroy;
	}
	public void setCategroy(String categroy) {
		this.categroy = categroy;
	}
	public String getImagePath() {
		return ImagePath;
	}
	public void setImagePath(String ImagePath) {
		this.ImagePath=ImagePath;
	}
	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", RestaurentID=" + RestaurentID + ", itemsName=" + itemsName
				+ ", Description=" + Description + ", price=" + price + ", isAvailable=" + isAvailable + ", categroy="
				+ categroy+"ImagePath="+ ImagePath + "]";
	}
}
