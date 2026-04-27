package com.learn.controller;

import com.learn.dao.UserDAO;
import com.learn.dto.UserDTO;
import com.learn.model.User;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CONTROLLER
 * The bridge between the View and the data layer.
 * It receives requests, calls the DAO, converts Models to DTOs,
 * and hands the result back to the View.
 * It does NOT display anything itself — that's the View's job.
 */
public class UserController {

    private final UserDAO userDAO;

    public UserController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    // Get all users — returns DTOs (not raw Models with passwords!)
    public List<UserDTO> getAllUsers() {
        List<User> users = userDAO.findAll();
        return users.stream()
                .map(u -> new UserDTO(u.getId(), u.getName(), u.getEmail()))
                .collect(Collectors.toList());
    }

    // Get one user by ID
    public UserDTO getUserById(int id) {
        User user = userDAO.findById(id);
        if (user == null) return null;
        return new UserDTO(user.getId(), user.getName(), user.getEmail());
    }

    // Create a new user
    public void createUser(String name, String email, String password) {
        User newUser = new User(0, name, email, password);
        userDAO.save(newUser);
    }

    // Delete a user
    public void deleteUser(int id) {
        userDAO.delete(id);
    }
}
