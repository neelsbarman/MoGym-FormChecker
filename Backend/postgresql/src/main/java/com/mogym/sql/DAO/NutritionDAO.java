package com.mogym.sql.DAO;

import com.mogym.sql.config.DatabaseConnection;
import com.mogym.sql.model.Nutrition;
import java.sql.*;
import java.util.*;

public class NutritionDAO {
    
    public List<Nutrition> getAllNutrition() throws SQLException {
        List<Nutrition> nutritionList = new ArrayList<>();
        String sql = "SELECT id, food_item, category, calories, protein, carbohydrates, fat, fiber, sugars, sodium FROM nutrition";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Nutrition nutrition = new Nutrition();
                nutrition.setId(rs.getInt("id"));
                nutrition.setFoodItem(rs.getString("food_item"));
                nutrition.setCategory(rs.getString("category"));
                nutrition.setCalories(rs.getDouble("calories"));
                nutrition.setProtein(rs.getDouble("protein"));
                nutrition.setCarbohydrates(rs.getDouble("carbohydrates"));
                nutrition.setFat(rs.getDouble("fat"));
                nutrition.setFiber(rs.getDouble("fiber"));
                nutrition.setSugars(rs.getDouble("sugars"));
                nutrition.setSodium(rs.getDouble("sodium"));
                
                nutritionList.add(nutrition);
            }
        }
        return nutritionList;
    }
    
    public List<Nutrition> getNutritionByCategory(String category) throws SQLException {
        List<Nutrition> nutritionList = new ArrayList<>();
        String sql = "SELECT id, food_item, category, calories, protein, carbohydrates, fat, fiber, sugars, sodium FROM nutrition WHERE category = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, category);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Nutrition nutrition = new Nutrition();
                    nutrition.setId(rs.getInt("id"));
                    nutrition.setFoodItem(rs.getString("food_item"));
                    nutrition.setCategory(rs.getString("category"));
                    nutrition.setCalories(rs.getDouble("calories"));
                    nutrition.setProtein(rs.getDouble("protein"));
                    nutrition.setCarbohydrates(rs.getDouble("carbohydrates"));
                    nutrition.setFat(rs.getDouble("fat"));
                    nutrition.setFiber(rs.getDouble("fiber"));
                    nutrition.setSugars(rs.getDouble("sugars"));
                    nutrition.setSodium(rs.getDouble("sodium"));
                    
                    nutritionList.add(nutrition);
                }
            }
        }
        return nutritionList;
    }
}
