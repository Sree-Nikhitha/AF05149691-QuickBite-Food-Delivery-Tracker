package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.FoodItem;
import util.DatabaseConnection;

public class FoodDAO {

    // Add food item
    public void addFoodItem(FoodItem item) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "INSERT INTO food_items(name, category, price, quantity) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, item.getName());
            ps.setString(2, item.getCategory());
            ps.setDouble(3, item.getPrice());
            ps.setInt(4, item.getQuantity());

            ps.executeUpdate();

            System.out.println("Food item added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View all food items
    public List<FoodItem> getAllFoodItems() {

        List<FoodItem> list = new ArrayList<>();

        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "SELECT * FROM food_items";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                FoodItem item = new FoodItem(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search by category
    public List<FoodItem> getFoodByCategory(String category) {

        List<FoodItem> list = new ArrayList<>();

        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "SELECT * FROM food_items WHERE category = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, category);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                FoodItem item = new FoodItem(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}