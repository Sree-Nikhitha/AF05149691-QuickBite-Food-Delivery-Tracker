package model;

import java.util.List;

public class Invoice {

    private int orderId;
    private List<FoodItem> items;
    private double totalAmount;
    private double tax;
    private double finalAmount;

    // Constructor
    public Invoice(int orderId, List<FoodItem> items, double totalAmount, double tax, double finalAmount) {
        this.orderId = orderId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.tax = tax;
        this.finalAmount = finalAmount;
    }

    // Getters
    public int getOrderId() {
        return orderId;
    }

    public List<FoodItem> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getTax() {
        return tax;
    }

    public double getFinalAmount() {
        return finalAmount;
    }
}