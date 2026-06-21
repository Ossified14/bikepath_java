/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.dao;

import com.mycompany.cycletrack.db.DBConnection;
import com.mycompany.cycletrack.model.Checkpoint;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author user
 */


public class CheckpointDAO {
    public List<Checkpoint> findByActivityId(int activityId) {
        List<Checkpoint> checkpoints = new ArrayList<>();
        String sql = "SELECT * FROM checkpoints WHERE activity_id = ? ORDER BY order_index ASC";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, activityId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                checkpoints.add(mapResultSetToCheckpoint(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return checkpoints;
    }

    public boolean save(Checkpoint checkpoint) {
        String sql = "INSERT INTO checkpoints (activity_id, name, order_index, type, checkpoint_at) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, checkpoint.getActivityId());
            stmt.setString(2, checkpoint.getName());
            stmt.setInt(3, checkpoint.getOrderIndex());
            stmt.setString(4, checkpoint.getType());
            stmt.setString(5, checkpoint.getCheckpointAt());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateOrderIndex(int checkpointId, int newOrderIndex) {
        String sql = "UPDATE checkpoints SET order_index = ? WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, newOrderIndex);
            stmt.setInt(2, checkpointId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateCheckpointTime(int checkpointId, String newDateTime) {
        String sql = "UPDATE checkpoints SET checkpoint_at = ? WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newDateTime);
            stmt.setInt(2, checkpointId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM checkpoints WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Checkpoint mapResultSetToCheckpoint(ResultSet rs) throws SQLException {
        return new Checkpoint(
            rs.getInt("id"),
            rs.getInt("activity_id"),
            rs.getString("name"),
            rs.getInt("order_index"),
            rs.getString("type"),
            rs.getString("checkpoint_at")
        );
    }
}

