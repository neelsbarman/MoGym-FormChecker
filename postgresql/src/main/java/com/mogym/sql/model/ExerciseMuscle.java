package com.mogym.sql.model;

public class ExerciseMuscle {
    private Exercises exercise;
    private Muscle muscle;
    public Exercises getExercise() {
        return exercise;
    }
    public void setExercise(Exercises exercise) {
        this.exercise = exercise;
    }
    public Muscle getMuscle() {
        return muscle;
    }
    public void setMuscle(Muscle muscle) {
        this.muscle = muscle;
    }
}
