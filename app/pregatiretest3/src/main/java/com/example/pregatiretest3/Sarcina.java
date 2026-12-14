package com.example.pregatiretest3;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Sarcina")
public class Sarcina {
    @PrimaryKey
    private int id;
    private int userId;
    private String title;
    private boolean completed;
    private float prioritate;

    public Sarcina(){}

    @Ignore
    public Sarcina (int id, int userId, String title, boolean completed, float prioritate){
        this.id=id;
        this.userId=userId;
        this.title=title;
        this.completed=completed;
        this.prioritate=prioritate;
    }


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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public float getPrioritate() {
        return prioritate;
    }

    public void setPrioritate(float prioritate) {
        this.prioritate = prioritate;
    }

    @Override
    public String toString(){
        return id+", "+title+", "+"completed: "+completed;
    }
}
