package com.pulsehms.admin.repository;

import com.pulsehms.shared.util.DBConnection;
import java.sql.Connection;

public class AdminRepository {

    private final Connection conn;

    public AdminRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

}