package com.learn.dao;

import com.learn.model.User;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO IMPLEMENTATION (In-Memory)
 * This simulates a database using a simple List.
 * In a real app, you'd use JDBC or JPA to talk to a real database here.
 * The rest of the app doesn't care HOW we store data — just that we do.
 */
public class UserDAOImpl implements UserDAO {

    // Simulated "database" — just a list in memory
    private List<User> database = new ArrayList<>();
    private int nextId = 1;

    public UserDAOImpl() {
        // Pre-load some fake users so you have data to play with
        database.add(new User(nextId++, "Alice",   "alice@email.com",   "hashed_pass_1"));
        database.add(new User(nextId++, "Bob",     "bob@email.com",     "hashed_pass_2"));
        database.add(new User(nextId++, "Charlie", "charlie@email.com", "hashed_pass_3"));
    }

    @Override
    public void save(User user) {
        user.setId(nextId++);
        database.add(user);
        System.out.println("[DAO] Saved: " + user);
    }

    @Override
    public User findById(int id) {
        return database.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(database); // return a copy
    }

    @Override
    public void update(User user) {
        for (int i = 0; i < database.size(); i++) {
            if (database.get(i).getId() == user.getId()) {
                database.set(i, user);
                System.out.println("[DAO] Updated: " + user);
                return;
            }
        }
        System.out.println("[DAO] User not found for update.");
    }

    @Override
    public void delete(int id) {
        boolean removed = database.removeIf(u -> u.getId() == id);
        System.out.println(removed ? "[DAO] Deleted user with id=" + id : "[DAO] User not found.");
    }
}
