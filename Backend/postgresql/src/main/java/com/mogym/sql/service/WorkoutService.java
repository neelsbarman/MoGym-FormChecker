package com.mogym.sql.service;

import com.mogym.sql.DAO.WorkoutDAO;
import com.mogym.sql.model.Workout;
import java.time.LocalDate;
import java.sql.SQLException;
import java.util.List;

public class WorkoutService {
    private WorkoutDAO dao = new WorkoutDAO();

    public void addWorkout(int userId, LocalDate date, String notes, String workoutType) throws SQLException {
        Workout workout = new Workout();
        workout.setUserId(userId);
        workout.setDate(date);
        workout.setNotes(notes);
        workout.setWorkout_type(workoutType);
        dao.insertWorkout(workout);
    }

    public void deleteWorkout(int workoutId) throws SQLException {
        dao.deleteWorkout(workoutId);
    }

    public List<Workout> getWorkoutByUserId(int userId) throws SQLException {
        return dao.getWorkoutByUserId(userId);
    }
}
