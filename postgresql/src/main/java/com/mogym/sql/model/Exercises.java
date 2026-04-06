package com.mogym.sql.model;

public class Exercises {
    private int id;
    private String name;
    private String description;
    private String difficulty; 
    private String equipment_name;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getDifficulty() {
        return difficulty;
    }
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    public String getEquipmentName() {
        return equipment_name;
    }
    public void setEquipmentName(String equipment_name) {
        this.equipment_name = equipment_name;
    }
}
