/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.controller;

import com.mycompany.cycletrack.dao.UserDAO;
import com.mycompany.cycletrack.db.SessionManager;
import com.mycompany.cycletrack.model.User;

/**
 *
 * @author user
 */
  

public class UserController {
    private UserDAO userDAO;

    public UserController() {
        this.userDAO = new UserDAO();
    }

    public String updateProfile(int userId, String username, String email, String password) {
        if (username.isEmpty() || email.isEmpty()) return "Username dan email tidak boleh kosong.";

        User user = userDAO.findById(userId);
        if (user == null) return "User tidak ditemukan.";

        user.setUsername(username);
        user.setEmail(email);
        if (!password.isEmpty()) {
            user.setPassword(password);
        }

        if (userDAO.update(user)) {
            SessionManager.getInstance().setCurrentUser(user);
            return "SUCCESS";
        }
        return "Gagal memperbarui profil.";
    }

    public User getUserById(int id) {
        return userDAO.findById(id);
    }
}
