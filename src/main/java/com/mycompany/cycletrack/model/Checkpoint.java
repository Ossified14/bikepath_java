/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.model;

/**
 *
 * @author user
 */


public class Checkpoint {
    private int id;
    private int activityId;
    private String name;
    private int orderIndex;
    private String type; 
    private String checkpointAt; 

    public Checkpoint() {}

    public Checkpoint(int id, int activityId, String name, int orderIndex, String type, String checkpointAt) {
        this.id = id;
        this.activityId = activityId;
        this.name = name;
        this.orderIndex = orderIndex;
        this.type = type;
        this.checkpointAt = checkpointAt;
    }

    public int getId() {
        return id; 
    }
    public void setId(int id) {
        this.id = id; 
    }
    public int getActivityId() {
        return activityId; 
    }
    public void setActivityId(int activityId) {
        this.activityId = activityId; 
    }
    public String getName() {
        return name; 
    }
    public void setName(String name) {
        this.name = name; 
    }
    public int getOrderIndex() {
        return orderIndex; 
    }
    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex; 
    }
    public String getType() {
        return type; 
    }
    public void setType(String type) {
        this.type = type; 
    }
    public String getCheckpointAt() {
        return checkpointAt; 
    }
    public void setCheckpointAt(String checkpointAt) {
        this.checkpointAt = checkpointAt; 
    }
}

