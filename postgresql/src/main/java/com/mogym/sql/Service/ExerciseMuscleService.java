package com.mogym.sql.Service;

import com.mogym.sql.DAO.ExerciseMuscleDAO;
import com.mogym.sql.model.ExerciseMuscle;
import java.sql.SQLException;


public class ExerciseMuscleService {
    private  ExerciseMuscleDAO dao = new ExerciseMuscleDAO();  
    
    public ExerciseMuscle getExerciseByExerciseID(int exerciseId) throws SQLException {
        return dao.getExerciseByExerciseID(exerciseId);
    }
    public ExerciseMuscle getExerciseByMuscleID(int muscleId) throws SQLException {
        return dao.getExerciseByMuscleID(muscleId);
    }
    public ExerciseMuscle getExerciseByEquipmentName(String equipmentName) throws SQLException {
        return dao.getExerciseByEquipmentName(equipmentName);
    }
}
