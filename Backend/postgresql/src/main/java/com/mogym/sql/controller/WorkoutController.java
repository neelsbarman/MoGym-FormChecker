package com.mogym.sql.controller;

import org.springframework.web.bind.annotation.*;
import com.mogym.sql.model.Workout;
import com.mogym.sql.service.WorkoutService;
import java.sql.*;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/workouts")
public class WorkoutController {
    private WorkoutService service = new WorkoutService();

    @PostMapping("/add")
    public void addWorkout(@RequestBody Workout workout) throws SQLException {
        service.addWorkout(workout.getUserId(), workout.getDate(), workout.getNotes(), workout.getWorkout_type());
    }

    @GetMapping("/{id}")
    public List<Workout> getWorkoutById(@PathVariable int id) throws SQLException {
        return service.getWorkoutByUserId(id);
    }

}
