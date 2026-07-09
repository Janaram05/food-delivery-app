package com.tap.Model;

public class Restaurent {
	int RestaurentId;
	String Name;
	String CuisineType;
	int DeliveryTime;
	String Address;
	int AdminUserId;
	double Rating;
	int IsActive;
	String ImagePath;
	
	public Restaurent(int restaurentId, String name, String cuisineType, int deliveryTime, String address,
			int adminUserId, double rating, int isActive,String ImagePath) {
		super();
		RestaurentId = restaurentId;
		Name = name;
		CuisineType = cuisineType;
		DeliveryTime = deliveryTime;
		Address = address;
		AdminUserId = adminUserId;
		Rating = rating;
		IsActive = isActive;
		this.ImagePath=ImagePath;
	}

	public Restaurent(String name2, String cuisineType2, int deliveryTime2, String address2, int adminUserId2,
			double rating2, int isActive2,String ImagePath) {
		// TODO Auto-generated constructor stub
		Name=name2;
		CuisineType=cuisineType2;
		DeliveryTime = deliveryTime2;
		Address = address2;
		AdminUserId = adminUserId2;
		Rating = rating2;
		IsActive = isActive2;
		this.ImagePath=ImagePath;
	}

	public int getRestaurentId() {
		return RestaurentId;
	}
	public void setRestaurentId(int restaurentId) {
		RestaurentId = restaurentId;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getCuisineType() {
		return CuisineType;
	}
	public void setCuisineType(String cuisineType) {
		CuisineType = cuisineType;
	}
	public int getDeliveryTime() {
		return DeliveryTime;
	}
	public void setDeliveryTime(int deliveryTime) {
		DeliveryTime = deliveryTime;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public int getAdminUserId() {
		return AdminUserId;
	}
	public void setAdminUserId(int adminUserId) {
		AdminUserId = adminUserId;
	}
	public double getRating() {
		return Rating;
	}
	public void setRating(double rating) {
		Rating = rating;
	}
	public int getIsActive() {
		return IsActive;
	}
	public void setIsActive(int isActive) {
		IsActive = isActive;
	}
	
	public String getImagePath() {
		return ImagePath;
	}
	public void setImagePath(String ImagePath) {
		this.ImagePath = ImagePath;
	}
	
	@Override
	public String toString() {
		return "Restaurent [RestaurentId=" + RestaurentId + ", Name=" + Name + ", CuisineType=" + CuisineType
				+ ", DeliveryTime=" + DeliveryTime + ", Address=" + Address + ", AdminUserId=" + AdminUserId
				+ ", Rating=" + Rating + ", IsActive=" + IsActive + ", ImagePath=" + ImagePath + "]";
	}
	
}
