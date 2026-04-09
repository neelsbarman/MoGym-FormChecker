package com.mogym.sql.controller;

import org.springframework.web.bind.annotation.*;
import com.mogym.sql.model.ExerciseMuscle;
import java.sql.*;
import java.util.List;
import java.lang.Throwable;
import com.mogym.sql.service.ExerciseMuscleService;

@RestController
@CrossOrigin
@RequestMapping("/exercise-muscle")
public class ExerciseMuscleController {
    private ExerciseMuscleService service = new ExerciseMuscleService();

    @GetMapping("/all")
    public List<ExerciseMuscle> getAll() {
        try {
            return service.getAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @GetMapping("/exercise/{exerciseId}")
    public ExerciseMuscle getExerciseByExerciseID(@PathVariable int exerciseId) {
        try {
            return service.getExerciseByExerciseID(exerciseId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @GetMapping("/muscle/{muscleId}")
    public List<ExerciseMuscle> getExerciseByMuscleID(@PathVariable int muscleId) {
        try {
            return service.getExerciseByMuscleID(muscleId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @GetMapping("/equipment/{equipmentName}")
    public List<ExerciseMuscle> getExerciseByEquipmentName(@PathVariable String equipmentName) {
        try {
            return service.getExerciseByEquipmentName(equipmentName);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }   
}
