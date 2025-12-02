package com.pluralsight;

import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/northwind";
        String user = "root";                     // your MySQL username
        String password = "password123";          // your MySQL password

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to Northwind!");

            // SQL query to get all products
            String sql = "SELECT ProductName FROM products";

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            // Display each product name
            while (rs.next()) {
                System.out.println(rs.getString("ProductName"));
            }

            conn.close();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
