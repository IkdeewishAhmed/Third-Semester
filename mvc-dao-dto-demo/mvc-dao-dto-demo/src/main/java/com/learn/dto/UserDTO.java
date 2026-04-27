package com.learn.dto;

/**
 * DTO (Data Transfer Object)
 * A simple container to carry data between layers.
 * Notice: NO password field here! We don't send sensitive data to the View.
 * DTOs have NO business logic — just fields, getters, and setters.
 */
public class UserDTO {

    private int id;
    private String name;
    private String email;

    public UserDTO(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // --- Getters & Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "UserDTO{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
