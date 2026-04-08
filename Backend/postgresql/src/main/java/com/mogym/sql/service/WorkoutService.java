package com.mogym.sql.service;

import com.mogym.sql.DAO.WorkoutDAO;
import com.mogym.sql.DAO.WorkoutDAO;
import com.mogym.sql.model.workout;
import java.time.LocalDate;
import java.sql.SQLException;

public class WorkoutService {
    private WorkoutDAO dao = new WorkoutDAO();

    public void addWorkout(int userId, LocalDate date, String notes, String workoutType) throws SQLException {
        workout workout = new workout();
        workout.setUserId(userId);
        workout.setDate(date);
        workout.setNotes(notes);
        workout.setWorkout_type(workoutType);
        dao.insertWorkout(workout);
    }

}
