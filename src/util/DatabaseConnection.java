package util;


import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/quickbite_db",
                "root",
                "Nikhitha@123"
            );

        } catch (Exception e) {
            System.out.println("Database connection error");
            e.printStackTrace();
        }

        return con;
    }
}