package model;

import java.time.LocalDateTime;

public class Order {

    private int orderId;
    private String customerName;
    private String address;
    private String status;
    private LocalDateTime orderTime;

    // Constructor
    public Order(int orderId, String customerName, String address, String status, LocalDateTime orderTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.address = address;
        this.status = status;
        this.orderTime = orderTime;
    }

    // Getters
    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAddress() {
        return address;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }
}