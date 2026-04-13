package com.mogym.sql.controller;

import com.mogym.sql.model.Nutrition;
import com.mogym.sql.service.NutritionService;
import org.springframework.web.bind.annotation.*;
import java.sql.SQLException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8080", allowCredentials = "true")
@RequestMapping("/nutrition")
public class NutritionController {
    private NutritionService service = new NutritionService();

    @GetMapping("/all")
    public List<Nutrition> getAllNutrition() {
        try {
            return service.getAllNutrition();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @GetMapping("/category/{category}")
    public List<Nutrition> getNutritionByCategory(@PathVariable String category) {
        try {
            return service.getNutritionByCategory(category);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
