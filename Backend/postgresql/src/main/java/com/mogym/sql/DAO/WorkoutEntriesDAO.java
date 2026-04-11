package com.mogym.sql.DAO;

import com.mogym.sql.config.DatabaseConnection;
import com.mogym.sql.model.WorkoutEntries;
import java.sql.*;
import java.util.*;

public class WorkoutEntriesDAO {
    public void insertWorkoutEntry(WorkoutEntries entry) throws SQLException {
        String sql = "INSERT INTO workout_entries (workout_id, exercise_id, sets, reps, weight, notes) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, entry.getWorkoutId());
            stmt.setInt(2, entry.getExerciseId());
            stmt.setInt(3, entry.getSets());
            stmt.setInt(4, entry.getReps());
            stmt.setDouble(5, entry.getWeight());
            stmt.setString(6, entry.getNotes());
            stmt.executeUpdate();
        }
    }

    public void deleteWorkoutEntry(int entryId) throws SQLException {
        String sql = "DELETE FROM workout_entries WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, entryId);
            stmt.executeUpdate();
        }
    }
    public List<WorkoutEntries> getWorkoutEntriesByWorkoutId(int workoutId) throws SQLException {
        List<WorkoutEntries> entries = new ArrayList<>();
        String sql = "SELECT * FROM workout_entries WHERE workout_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, workoutId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    WorkoutEntries entry = new WorkoutEntries();
                    entry.setId(rs.getInt("id"));
                    entry.setWorkoutId(rs.getInt("workout_id"));
                    entry.setExerciseId(rs.getInt("exercise_id"));
                    entry.setSets(rs.getInt("sets"));
                    entry.setReps(rs.getInt("reps"));
                    entry.setWeight(rs.getDouble("weight"));
                    entry.setNotes(rs.getString("notes"));
                    entries.add(entry);
                }
            }
        }
        return entries;
    }       
}
