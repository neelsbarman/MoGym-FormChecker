package com.mogym.sql.DAO;

import com.mogym.sql.model.Exercises;
import com.mogym.sql.config.DatabaseConnection;
import java.util.*;
import java.sql.*;

public class ExerciseDAO {
    public List<Exercises> displayExercises() throws SQLException {
        List<Exercises> list = new ArrayList<>();
        String sql = "SELECT * FROM exercises";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Exercises exercise = new Exercises();
                exercise.setId(rs.getInt("id"));
                exercise.setName(rs.getString("name"));
                exercise.setDescription(rs.getString("description"));
                exercise.setDifficulty(rs.getString("difficulty"));
                exercise.setEquipmentName(rs.getString("equipment_name"));
                list.add(exercise);
            }
        }
        return list;
    }
    public Exercises getExerciseById(int id) throws SQLException {
        String sql = "SELECT * FROM exercises WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Exercises exercise = new Exercises();
                    exercise.setId(rs.getInt("id"));
                    exercise.setName(rs.getString("name"));
                    exercise.setDescription(rs.getString("description"));
                    exercise.setDifficulty(rs.getString("difficulty"));
                    exercise.setEquipmentName(rs.getString("equipment_name"));
                    return exercise;
                }
            }
        }
        return null;
    }
}
