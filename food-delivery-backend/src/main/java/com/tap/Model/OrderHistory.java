package com.tap.Model;



import java.sql.Timestamp;
import java.util.List;

public class OrderHistory {

    private int orderId;
    private Timestamp orderDate;
    private float totalAmount;
    private String status;
    private String paymentMethod;

    private List<CartItem> items;

    public OrderHistory(int orderId,
                        Timestamp orderDate,
                        float totalAmount,
                        String status,
                        String paymentMethod,
                        List<CartItem> items) {

        this.orderId = orderId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.items = items;
    }

    public int getOrderId() {
        return orderId;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public List<CartItem> getItems() {
        return items;
    }
}
