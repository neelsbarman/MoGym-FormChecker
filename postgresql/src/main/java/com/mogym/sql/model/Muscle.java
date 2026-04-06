package com.mogym.sql.model;

public class Muscle {
    private int id;
    private String name;    
    private String muscle_group;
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
    public String getMuscle_group() {
        return muscle_group;
    }
    public void setMuscle_group(String muscle_group) {
        this.muscle_group = muscle_group;
    }
    
}
