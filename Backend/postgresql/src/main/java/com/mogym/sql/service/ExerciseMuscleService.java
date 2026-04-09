package com.mogym.sql.service;

import com.mogym.sql.DAO.ExerciseMuscleDAO;
import com.mogym.sql.model.ExerciseMuscle;
import java.util.List;
import java.sql.SQLException;


public class ExerciseMuscleService {
    private  ExerciseMuscleDAO dao = new ExerciseMuscleDAO();  

    public List<ExerciseMuscle> getAll() throws SQLException {
        return dao.getAll();
    }
    
    public ExerciseMuscle getExerciseByExerciseID(int exerciseId) throws SQLException {
        return dao.getExerciseByExerciseID(exerciseId);
    }
    public List<ExerciseMuscle> getExerciseByMuscleID(int muscleId) throws SQLException {
        return dao.getExerciseByMuscleID(muscleId);
    }
    public List<ExerciseMuscle> getExerciseByEquipmentName(String equipmentName) throws SQLException {
        return dao.getExerciseByEquipmentName(equipmentName);
    }
}
