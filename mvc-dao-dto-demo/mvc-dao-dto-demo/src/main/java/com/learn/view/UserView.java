package com.learn.view;

import com.learn.dto.UserDTO;
import java.util.List;

/**
 * VIEW
 * Responsible ONLY for displaying data to the user.
 * It receives DTOs from the Controller and prints them.
 * It NEVER talks to the database directly.
 * It NEVER contains business logic.
 */
public class UserView {

    public void showAllUsers(List<UserDTO> users) {
        System.out.println("\n===== ALL USERS =====");
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (UserDTO user : users) {
                System.out.println("  [" + user.getId() + "] " + user.getName() + " — " + user.getEmail());
            }
        }
        System.out.println("=====================\n");
    }

    public void showUser(UserDTO user) {
        if (user == null) {
            System.out.println("\n[View] User not found.\n");
        } else {
            System.out.println("\n===== USER DETAILS =====");
            System.out.println("  ID    : " + user.getId());
            System.out.println("  Name  : " + user.getName());
            System.out.println("  Email : " + user.getEmail());
            System.out.println("========================\n");
        }
    }

    public void showMessage(String message) {
        System.out.println("[View] " + message);
    }
}
