package com.mogym.sql.DAO;

import com.mogym.sql.model.Muscle;
import com.mogym.sql.config.DatabaseConnection;
import java.util.*;
import java.sql.*;

public class MuslceDAO {
    public Muscle getMuscleById(int id) throws SQLException {
        String sql = "SELECT * FROM muscle WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Muscle m = new Muscle();
                    m.setId(rs.getInt("id"));
                    m.setName(rs.getString("name"));
                    return m;
                }
            }
        }
        return null;
    }
}
