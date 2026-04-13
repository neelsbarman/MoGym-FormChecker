package com.mogym.sql.DAO;

import com.mogym.sql.config.DatabaseConnection;
import com.mogym.sql.model.Workout;
import java.sql.*;
import java.util.*;

public class WorkoutDAO {
    public void insertWorkout(Workout workout) throws SQLException {
        String sql = "INSERT INTO workout (userid, workout_date, notes, workout_type) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, workout.getUserId());
            stmt.setDate(2, java.sql.Date.valueOf(workout.getDate()));
            stmt.setString(3, workout.getNotes());
            stmt.setString(4, workout.getWorkout_type());
            stmt.executeUpdate();
        }
    }
    public Workout getWorkoutById(int workoutId) throws SQLException {
        String sql = "SELECT * FROM workout WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, workoutId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Workout workout = new Workout();
                    workout.setId(rs.getInt("id"));
                    workout.setUserId(rs.getInt("userid"));
                    workout.setDate(rs.getDate("workout_date").toLocalDate());
                    workout.setNotes(rs.getString("notes"));
                    workout.setWorkout_type(rs.getString("workout_type"));
                    return workout;
                }
            }
        }
        return null;
    }

    public void deleteWorkout(int workoutId) throws SQLException {
        String sql = "DELETE FROM workout WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, workoutId);
            stmt.executeUpdate();
        }
    }

    public List<Workout> getWorkoutByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM workout WHERE userid = ?";
        List<Workout> workouts = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Workout workout = new Workout();
                    workout.setId(rs.getInt("id"));
                    workout.setUserId(rs.getInt("userid"));
                    workout.setDate(rs.getDate("workout_date").toLocalDate());
                    workout.setNotes(rs.getString("notes"));
                    workout.setWorkout_type(rs.getString("workout_type"));
                    workouts.add(workout);
                }
            }
        }
        return workouts;
    }
}
