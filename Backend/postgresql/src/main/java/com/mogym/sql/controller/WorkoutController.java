package com.mogym.sql.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.mogym.sql.model.Workout;
import com.mogym.sql.service.UserService;
import com.mogym.sql.service.WorkoutService;
import jakarta.servlet.http.HttpSession;
import java.sql.*;
import java.util.List;

@RestController
@RequestMapping("/workouts")
public class WorkoutController {
    private WorkoutService service = new WorkoutService();
    private UserService userService = new UserService();

    @PostMapping("/add")
    public ResponseEntity<?> addWorkout(@RequestBody Workout workout, HttpSession session) throws SQLException {
        String username = (String) session.getAttribute("username");

        if (username == null) {
        return ResponseEntity.status(401).body("User not logged in");
        }
        int userId = userService.getUserIdbyUsername(username);

        service.addWorkout(userId, workout.getDate(), workout.getNotes(), workout.getWorkout_type());
        return ResponseEntity.ok("Workout added successfully");
    }

    @DeleteMapping("/delete/{workoutId}")
    public void deleteWorkout(@PathVariable int workoutId) throws SQLException {
        service.deleteWorkout(workoutId);
    }

    @GetMapping("/getWorkouts")
    public List<Workout> getWorkoutById(HttpSession session) throws SQLException {
        String username = (String) session.getAttribute("username");
        int userId = userService.getUserIdbyUsername(username);
        return service.getWorkoutByUserId(userId);
    }

}
