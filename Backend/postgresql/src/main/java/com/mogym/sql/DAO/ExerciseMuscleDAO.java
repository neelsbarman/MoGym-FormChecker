package com.mogym.sql.DAO;

import com.mogym.sql.config.DatabaseConnection;
import com.mogym.sql.model.Muscle;
import com.mogym.sql.model.ExerciseMuscle;
import com.mogym.sql.model.Exercises;

import java.sql.*;
import java.util.*;

public class ExerciseMuscleDAO {

    public List<ExerciseMuscle> getAll() throws SQLException {
        String sql = "SELECT e.id AS exercise_id, e.name AS exercise_name, e.description AS exercise_description, e.difficulty AS exercise_difficulty, e.equipment_name AS equipment_name, m.id AS muscle_id, m.name AS muscle_name " +
                     "FROM exercise_muscle em " +
                     "JOIN exercises e ON em.exercise_id = e.id " +
                     "JOIN muscle m ON em.muscle_id = m.id";
        List<ExerciseMuscle> exerciseMuscleList = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                ExerciseMuscle eam = new ExerciseMuscle();
                Exercises exercise = new Exercises();
                Muscle muscle = new Muscle();
                
                exercise.setId(rs.getInt("exercise_id"));
                exercise.setName(rs.getString("exercise_name"));
                exercise.setDescription(rs.getString("exercise_description")); 
                exercise.setDifficulty(rs.getString("exercise_difficulty"));
                exercise.setEquipmentName(rs.getString("equipment_name"));
                
                muscle.setId(rs.getInt("muscle_id"));
                muscle.setName(rs.getString("muscle_name"));
                
                eam.setExercise(exercise);
                eam.setMuscle(muscle);
                
                exerciseMuscleList.add(eam);
             }
        }
        return exerciseMuscleList;
    }
    public ExerciseMuscle getExerciseByExerciseID(int exerciseId) throws SQLException {
        String sql = "SELECT e.id AS exercise_id, e.name AS exercise_name, e.description AS exercise_description, e.difficulty AS exercise_difficulty, e.equipment_name AS equipment_name, m.id AS muscle_id, m.name AS muscle_name " +
                     "FROM exercise_muscle em " +
                     "JOIN exercises e ON em.exercise_id = e.id " +
                     "JOIN muscle m ON em.muscle_id = m.id " +
                     "WHERE em.exercise_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, exerciseId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    ExerciseMuscle eam = new ExerciseMuscle();
                    Exercises exercise = new Exercises();
                    Muscle muscle = new Muscle();
                    
                    exercise.setId(rs.getInt("exercise_id"));
                    exercise.setName(rs.getString("exercise_name"));
                    exercise.setDescription(rs.getString("exercise_description")); 
                    exercise.setDifficulty(rs.getString("exercise_difficulty"));
                    exercise.setEquipmentName(rs.getString("equipment_name"));
                    
                    muscle.setId(rs.getInt("muscle_id"));
                    muscle.setName(rs.getString("muscle_name"));
                    
                    eam.setExercise(exercise);
                    eam.setMuscle(muscle);
                    
                    return eam;
                }
            }
        }
        return null;
    }
    
    public List<ExerciseMuscle> getExerciseByMuscleID(int muscleId) throws SQLException {
        String sql = "SELECT e.id AS exercise_id, e.name AS exercise_name, e.description AS exercise_description, e.difficulty AS exercise_difficulty, e.equipment_name AS equipment_name, m.id AS muscle_id, m.name AS muscle_name " +
                     "FROM exercise_muscle em " +
                     "JOIN exercises e ON em.exercise_id = e.id " +
                     "JOIN muscle m ON em.muscle_id = m.id " +
                     "WHERE em.muscle_id = ?";
        List<ExerciseMuscle> exerciseMuscleList = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, muscleId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ExerciseMuscle eam = new ExerciseMuscle();
                    Exercises exercise = new Exercises();
                    Muscle muscle = new Muscle();
                    
                    exercise.setId(rs.getInt("exercise_id"));
                    exercise.setName(rs.getString("exercise_name"));
                    exercise.setDescription(rs.getString("exercise_description")); 
                    exercise.setDifficulty(rs.getString("exercise_difficulty"));
                    exercise.setEquipmentName(rs.getString("equipment_name"));
                    
                    muscle.setId(rs.getInt("muscle_id"));
                    muscle.setName(rs.getString("muscle_name"));
                    
                    eam.setExercise(exercise);
                    eam.setMuscle(muscle);
                    
                    exerciseMuscleList.add(eam);
                }
            }
        }
        return exerciseMuscleList;
    }

    public List<ExerciseMuscle> getExerciseByEquipmentName(String equipmentName) throws SQLException {
        String sql = "SELECT e.id AS exercise_id, e.name AS exercise_name, e.description AS exercise_description, e.difficulty AS exercise_difficulty, e.equipment_name AS equipment_name, m.id AS muscle_id, m.name AS muscle_name " +
                     "FROM exercise_muscle em " +
                     "JOIN exercises e ON em.exercise_id = e.id " +
                     "JOIN muscle m ON em.muscle_id = m.id " +
                     "WHERE e.equipment_name = ?";
        List<ExerciseMuscle> exerciseMuscleList = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, equipmentName);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ExerciseMuscle eam = new ExerciseMuscle();
                    Exercises exercise = new Exercises();
                    Muscle muscle = new Muscle();
                    
                    exercise.setId(rs.getInt("exercise_id"));
                    exercise.setName(rs.getString("exercise_name"));
                    exercise.setDescription(rs.getString("exercise_description")); 
                    exercise.setDifficulty(rs.getString("exercise_difficulty"));
                    exercise.setEquipmentName(rs.getString("equipment_name"));
                    
                    muscle.setId(rs.getInt("muscle_id"));
                    muscle.setName(rs.getString("muscle_name"));
                    
                    eam.setExercise(exercise);
                    eam.setMuscle(muscle);
                    
                    exerciseMuscleList.add(eam);
                }
            }
        }
        return exerciseMuscleList;
    }
}
