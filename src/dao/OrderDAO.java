package dao;

import java.sql.*;
import java.util.*;

import model.FoodItem;
import model.Order;
import util.DatabaseConnection;

public class OrderDAO {

    // Place order
    public int placeOrder(Order order, Map<Integer, Integer> items) {

        int orderId = 0;

        try {
            Connection con = DatabaseConnection.getConnection();

            // Insert into orders table
            String orderQuery = "INSERT INTO orders(customer_name, address, status) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(orderQuery, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, order.getCustomerName());
            ps.setString(2, order.getAddress());
            ps.setString(3, "Pending");

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            // Insert into order_items table
            String itemQuery = "INSERT INTO order_items(order_id, food_id, quantity) VALUES (?, ?, ?)";
            PreparedStatement psItem = con.prepareStatement(itemQuery);

            for (Map.Entry<Integer, Integer> entry : items.entrySet()) {
                psItem.setInt(1, orderId);
                psItem.setInt(2, entry.getKey()); // food_id
                psItem.setInt(3, entry.getValue()); // quantity
                psItem.executeUpdate();
            }

            System.out.println("Order placed successfully! Order ID: " + orderId);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }

    // Update order status
    public void updateStatus(int orderId, String status) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "UPDATE orders SET status = ? WHERE order_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, orderId);

            ps.executeUpdate();

            System.out.println("Order status updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View all orders
    public List<Order> getAllOrders() {

        List<Order> list = new ArrayList<>();

        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "SELECT * FROM orders";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Order order = new Order(
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getString("address"),
                        rs.getString("status"),
                        rs.getTimestamp("order_time").toLocalDateTime()
                );

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}