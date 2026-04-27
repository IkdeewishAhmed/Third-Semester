package com.learn.model;

/**
 * MODEL
 * Represents the core data structure of a User in our app.
 * This is the "real" object that maps to a database row.
 * It can contain business logic (rules about the data).
 */
public class User {

    private int id;
    private String name;
    private String email;
    private String password; // sensitive field — we won't expose this in the DTO!

    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // --- Getters & Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
