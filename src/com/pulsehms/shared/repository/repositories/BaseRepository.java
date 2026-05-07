package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.util.DBConnection;

public class BaseRepository {
    protected final java.sql.Connection conn;
    BaseRepository(){
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }
}
