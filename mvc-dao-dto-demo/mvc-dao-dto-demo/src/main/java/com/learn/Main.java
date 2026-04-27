package com.learn;

import com.learn.controller.UserController;
import com.learn.dao.UserDAOImpl;
import com.learn.dto.UserDTO;
import com.learn.view.UserView;

import java.util.List;

/**
 * MAIN — Entry point
 * This wires everything together and runs some demo actions.
 * Think of this as simulating what would happen in a real web request.
 *
 * FLOW:
 *   Main → Controller → DAO → (Model) → DTO → View
 */
public class Main {

    public static void main(String[] args) {

        // --- Wire up the app ---
        UserDAOImpl userDAO       = new UserDAOImpl();   // talks to the "database"
        UserController controller = new UserController(userDAO);
        UserView view             = new UserView();

        // -----------------------------------------------
        // 1. Show all users
        // -----------------------------------------------
        view.showMessage("Fetching all users...");
        List<UserDTO> allUsers = controller.getAllUsers();
        view.showAllUsers(allUsers);

        // -----------------------------------------------
        // 2. Get a specific user by ID
        // -----------------------------------------------
        view.showMessage("Fetching user with ID=2...");
        UserDTO user = controller.getUserById(2);
        view.showUser(user);

        // -----------------------------------------------
        // 3. Create a new user
        // -----------------------------------------------
        view.showMessage("Creating a new user...");
        controller.createUser("Diana", "diana@email.com", "secret123");
        view.showAllUsers(controller.getAllUsers());

        // -----------------------------------------------
        // 4. Delete a user
        // -----------------------------------------------
        view.showMessage("Deleting user with ID=1...");
        controller.deleteUser(1);
        view.showAllUsers(controller.getAllUsers());

        // -----------------------------------------------
        // 5. Try to find a user that doesn't exist
        // -----------------------------------------------
        view.showMessage("Fetching user with ID=99 (doesn't exist)...");
        view.showUser(controller.getUserById(99));

        // -----------------------------------------------
        // TODO for you to try:
        // - Add an updateUser() method to the controller
        // - Add a searchByName() method to the DAO
        // - Create a ProductDAO + ProductDTO following the same pattern
        // -----------------------------------------------
    }
}
