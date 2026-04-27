package com.learn.dao;

import com.learn.model.User;
import java.util.List;

/**
 * DAO INTERFACE
 * Defines the contract for all database operations on User.
 * Using an interface is good practice — you can swap implementations
 * (e.g., real DB vs fake in-memory DB for testing) easily.
 */
public interface UserDAO {

    void save(User user);           // CREATE
    User findById(int id);          // READ one
    List<User> findAll();           // READ all
    void update(User user);         // UPDATE
    void delete(int id);            // DELETE
}
