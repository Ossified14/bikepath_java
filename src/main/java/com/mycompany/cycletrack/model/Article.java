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
    
public class Article {
    private int id;
    private int userId;
    private String title;
    private String content;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Article() {}

    public Article(int id, int userId, String title, String content, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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
    public String getContent() {
        return content; 
    }
    public void setContent(String content) {
        this.content = content; 
    }
    public Timestamp getCreatedAt() {
        return createdAt; 
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt; 
    }
    public Timestamp getUpdatedAt() {
        return updatedAt; 
    }
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt; 
    }
}


