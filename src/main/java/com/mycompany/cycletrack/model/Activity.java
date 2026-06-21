/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.model;
import java.sql.Timestamp;
/**
 *
 * @author user
 */

public class Activity {
    private int id;
    private int userId;
    private String title;
    private String description;
    private Timestamp createdAt;

    public Activity() {}

    public Activity(int id, int userId, String title, String description, Timestamp createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.createdAt = createdAt;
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
    public String getDescription() {
        return description; 
    }
    public void setDescription(String description) {
        this.description = description; 
    }
    public Timestamp getCreatedAt() {
        return createdAt; 
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt; 
    }
}

