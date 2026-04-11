package com.mogym.sql.model;

import java.time.LocalDate;

public class Workout {
    private int id; 
    private int userId;
    LocalDate workout_date;
    String notes;
    String workout_type;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDate getDate() {
        return workout_date;
    }

    public void setDate(LocalDate workout_date) {
        this.workout_date = workout_date;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getWorkout_type() {
        return workout_type;
    }

    public void setWorkout_type(String workout_type) {
        this.workout_type = workout_type;
    }

}
