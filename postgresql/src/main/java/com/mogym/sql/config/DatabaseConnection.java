package com.mogym.sql.config;

import java.sql.*; 

public class DatabaseConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/mogdb";
        String user = "postgres";
        String psswd = "applepie666"; 
        return DriverManager.getConnection(url, user, psswd);
    }
}
