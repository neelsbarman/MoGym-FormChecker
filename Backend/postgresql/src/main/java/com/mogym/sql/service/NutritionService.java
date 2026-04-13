package com.mogym.sql.service;

import com.mogym.sql.DAO.NutritionDAO;
import com.mogym.sql.model.Nutrition;
import java.sql.SQLException;
import java.util.List;

public class NutritionService {
    private NutritionDAO dao = new NutritionDAO();

    public List<Nutrition> getAllNutrition() throws SQLException {
        return dao.getAllNutrition();
    }

    public List<Nutrition> getNutritionByCategory(String category) throws SQLException {
        return dao.getNutritionByCategory(category);
    }
}
