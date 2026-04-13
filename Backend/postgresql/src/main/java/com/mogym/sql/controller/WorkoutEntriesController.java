package com.mogym.sql.controller;

import com.mogym.sql.model.WorkoutEntries;
import com.mogym.sql.service.WorkoutEntriesService;
import org.springframework.web.bind.annotation.*;
import java.sql.SQLException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8080", allowCredentials = "true")
@RequestMapping("/workout-entries")
public class WorkoutEntriesController {
        private final WorkoutEntriesService service = new WorkoutEntriesService();
        
        @PostMapping("/{workoutId}/entry")
        public void addWorkoutEntry(@PathVariable int workoutId, @RequestBody WorkoutEntries entry) throws SQLException {
            service.addWorkoutEntry(workoutId, entry.getExerciseId(), entry.getSets(), entry.getReps(), entry.getWeight(), entry.getNotes());
        }
        
        @DeleteMapping("/entry/{entryId}")
        public void deleteWorkoutEntry(@PathVariable int entryId) throws SQLException {
            service.deleteWorkoutEntry(entryId);
        }

        @GetMapping("/{workoutId}/entries")
        public List<WorkoutEntries> getWorkoutEntriesByWorkoutId(@PathVariable int workoutId) throws SQLException {
            return service.getWorkoutEntriesByWorkoutId(workoutId);
        }


}
