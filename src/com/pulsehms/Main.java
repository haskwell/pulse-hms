package com.pulsehms;

import com.pulsehms.util.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        // Use try-with-resources to ensure resources are closed automatically
        try (Connection conn = DBConnection.getConnection()) {

            if (conn != null) {
                System.out.println("Connection successful!");

                // 1. Create a statement
                Statement stmt = conn.createStatement();

                // 2. Execute the query
                String sql = "SELECT id, name FROM users";
                ResultSet rs = stmt.executeQuery(sql);

                // 3. Process the results
                System.out.println("ID | Name");
                System.out.println("---------");
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    System.out.println(id + " | " + name);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}