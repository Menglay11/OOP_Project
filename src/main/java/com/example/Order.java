package com.example;

public class Order {
    private String orderId;
    private Clothing clothing;
    private int quantity;
    private double totalPrice;

    public Order(String orderId, Clothing clothing, int quantity) {
        this.orderId = orderId;
        this.clothing = clothing;
        this.quantity = quantity;
        this.totalPrice = clothing.getPrice() * quantity;
    }

    public String getOrderId() {
        return orderId;
    }   

    public Clothing getClothing() {
        return clothing;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setOrderId(String orderId) {
        if (orderId == null || orderId.isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be null or empty");
        }
        this.orderId = orderId;
    }

    public void setClothing(Clothing clothing) {
        if (clothing == null) {
            throw new IllegalArgumentException("Clothing cannot be null");
        }
        this.clothing = clothing;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        this.quantity = quantity;
        this.totalPrice = clothing.getPrice() * quantity;
    }
}

public class Payment {
    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        // Process payment logic here
        System.out.println("Payment of $" + amount + " processed successfully.");
    }
}
