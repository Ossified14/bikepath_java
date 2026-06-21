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


public class AuthController {
    private UserDAO userDAO;

    public AuthController() {
        this.userDAO = new UserDAO();
    }

    public String login(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return "Username dan password tidak boleh kosong.";
        }

        User user = userDAO.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            SessionManager.getInstance().setCurrentUser(user);
            return "SUCCESS";
        }
        return "Username atau password salah.";
    }

    public String register(String username, String email, String password) {
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "Semua field harus diisi.";
        }

        if (userDAO.findByUsername(username) != null) {
            return "Username sudah digunakan.";
        }

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(password);

        if (userDAO.save(newUser)) {
            return "SUCCESS";
        }
        return "Gagal melakukan registrasi.";
    }
}
