/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.dao;

import com.mycompany.cycletrack.db.DBConnection;
import com.mycompany.cycletrack.model.Article;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author user
 */

public class ArticleDAO {
    public List<Article> findAll() {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT * FROM articles ORDER BY created_at DESC";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return articles;
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                articles.add(mapResultSetToArticle(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }

    public Article findById(int id) {
        String sql = "SELECT * FROM articles WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToArticle(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean save(Article article) {
        System.out.println("DEBUG: ArticleDAO.save called for user_id: " + article.getUserId());
        String sql = "INSERT INTO articles (user_id, title, content) VALUES (?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, article.getUserId());
            stmt.setString(2, article.getTitle());
            stmt.setString(3, article.getContent());
            int affectedRows = stmt.executeUpdate();
            System.out.println("DEBUG: ArticleDAO.save affectedRows: " + affectedRows);
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println("DEBUG: ArticleDAO.save SQLException: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Article article) {
        String sql = "UPDATE articles SET title = ?, content = ? WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, article.getTitle());
            stmt.setString(2, article.getContent());
            stmt.setInt(3, article.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM articles WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Article mapResultSetToArticle(ResultSet rs) throws SQLException {
        return new Article(
            rs.getInt("id"),
            rs.getInt("user_id"),
            rs.getString("title"),
            rs.getString("content"),
            rs.getTimestamp("created_at"),
            rs.getTimestamp("updated_at")
        );
    }
}

