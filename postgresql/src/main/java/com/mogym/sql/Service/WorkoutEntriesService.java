package com.mogym.sql.service;

import com.mogym.sql.DAO.WorkoutEntriesDAO;
import com.mogym.sql.model.WorkoutEntries;
import java.sql.SQLException;
import java.util.List;

public class WorkoutEntriesService {
    private WorkoutEntriesDAO dao = new WorkoutEntriesDAO();

    public void addWorkoutEntry(int workoutId, int exerciseId, int sets, int reps, double weight, String notes) throws SQLException {
        WorkoutEntries entry = new WorkoutEntries();
        entry.setWorkoutId(workoutId);
        entry.setExerciseId(exerciseId);
        entry.setSets(sets);
        entry.setReps(reps);
        entry.setWeight(weight);
        entry.setNotes(notes);
        dao.insertWorkoutEntry(entry);
    }

    /*public void addWorkoutEntries(int workoutId, List<WorkoutEntries> entries) throws SQLException {
        for (WorkoutEntries entry : entries) {
            entry.setWorkoutId(workoutId);
            dao.insertWorkoutEntry(entry);
        }
    }*/

    public List<WorkoutEntries> getWorkoutEntriesByWorkoutId(int workoutId) throws SQLException {
        return dao.getWorkoutEntriesByWorkoutId(workoutId);
    }
}
