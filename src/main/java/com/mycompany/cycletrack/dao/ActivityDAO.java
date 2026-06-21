/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.dao;

import com.mycompany.cycletrack.db.DBConnection;
import com.mycompany.cycletrack.model.Activity;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author user
 */
public class ActivityDAO {
      public List<Activity> findByUserId(int userId) {
        List<Activity> activities = new ArrayList<>();
        String sql = "SELECT * FROM activities WHERE user_id = ? ORDER BY created_at DESC";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return activities;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                activities.add(mapResultSetToActivity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return activities;
    }

    public Activity findById(int id) {
        String sql = "SELECT * FROM activities WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToActivity(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int save(Activity activity) {
        System.out.println("DEBUG: ActivityDAO.save called for user_id: " + activity.getUserId());
        String sql = "INSERT INTO activities (user_id, title, description) VALUES (?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, activity.getUserId());
            stmt.setString(2, activity.getTitle());
            stmt.setString(3, activity.getDescription());
            int affectedRows = stmt.executeUpdate();
            System.out.println("DEBUG: ActivityDAO.save affectedRows: " + affectedRows);
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int id = generatedKeys.getInt(1);
                        System.out.println("DEBUG: ActivityDAO.save success, generated ID: " + id);
                        return id;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("DEBUG: ActivityDAO.save SQLException: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Activity activity) {
        String sql = "UPDATE activities SET title = ?, description = ? WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, activity.getTitle());
            stmt.setString(2, activity.getDescription());
            stmt.setInt(3, activity.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM activities WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Activity mapResultSetToActivity(ResultSet rs) throws SQLException {
        return new Activity(
            rs.getInt("id"),
            rs.getInt("user_id"),
            rs.getString("title"),
            rs.getString("description"),
            rs.getTimestamp("created_at")
        );
    }
}


