package com.tap.DAO;

import java.util.List;

import com.tap.Model.Cart;

public interface CartDAO {
	 void addCart(Cart cart);
	 Cart getCartItem(int userId,int menuId);
	 void updateQuantity(int cartId,int quantity);
	 List<Cart> getCartByuserId(int userId);
	 void deleteCart(int cartId);
	 void clearCart(int userId);
}
