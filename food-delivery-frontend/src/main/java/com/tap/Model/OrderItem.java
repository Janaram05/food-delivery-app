package com.tap.Model;

public class OrderItem {
		int orderItemId;
		int orderId;
		int menuId;
		int quantity;
		float itemtotal;
		
		String itemsName;
		String imagePath;
		float price;
		public OrderItem(int orderItemId, int orderId, int menuId, int quantity, float itemtotal, String itemsName,
				String imagePath, float price) {
			super();
			this.orderItemId = orderItemId;
			this.orderId = orderId;
			this.menuId = menuId;
			this.quantity = quantity;
			this.itemtotal = itemtotal;
			this.itemsName = itemsName;
			this.imagePath = imagePath;
			this.price = price;
		}

		public String getItemsName() {
			return itemsName;
		}

		public void setItemsName(String itemsName) {
			this.itemsName = itemsName;
		}

		public String getImagePath() {
			return imagePath;
		}

		public void setImagePath(String imagePath) {
			this.imagePath = imagePath;
		}

		public float getPrice() {
			return price;
		}

		public void setPrice(float price) {
			this.price = price;
		}

		public OrderItem(int orderId, int menuId, int quantity, float itemtotal) {
			super();
			this.orderId = orderId;
			this.menuId = menuId;
			this.quantity = quantity;
			this.itemtotal = itemtotal;
		}
		
		public OrderItem(int order_Item_id, int order_id, int menu_id, int quantity, float itemtotal2) {
			// TODO Auto-generated constructor stub
			this.orderItemId=order_Item_id;
			this.orderId = order_id;
			this.menuId = menu_id;
			this.quantity = quantity;
			this.itemtotal = itemtotal2;
		}

		public int getOrderItemId() {
			return orderItemId;
		}
		public void setOrderItemId(int orderItemId) {
			this.orderItemId = orderItemId;
		}
		public int getOrderId() {
			return orderId;
		}
		public void setOrderId(int orderId) {
			this.orderId = orderId;
		}
		public int getMenuId() {
			return menuId;
		}
		public void setMenuId(int menuId) {
			this.menuId = menuId;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		public float getItemtotal() {
			return itemtotal;
		}
		public void setItemtotal(float itemtotal) {
			this.itemtotal = itemtotal;
		}
		
		@Override
		public String toString() {
			return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + ", menuId=" + menuId
					+ ", quantity=" + quantity + ", itemtotal=" + itemtotal + "]";
		}
}
