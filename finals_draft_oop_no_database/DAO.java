package finals_draft_oop_no_database;

import java.sql.*;
import java.util.*;


class DAO {
    private final List<User> users = new ArrayList<>();
    private int nextId = 1;

    public DAO() {
        // Sample admin account
        users.add(new Admin_user(nextId++, "admin", "admin123", "admin@mail.com"));
    }

    // Insert new user
    public boolean insertUser(User u) {
        for (User existing : users) {
            if (existing.getUsername().equalsIgnoreCase(u.getUsername())) {
                System.out.println("Username already taken.");
                return false;
            }
        }
        u.setUserId(nextId++);
        users.add(u);
        System.out.println("User " + u.getUsername() + " added successfully.");
        return true;
    }

    // Login user
    public User loginUser(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        // create object
        //assign values to the object
        //add them to an array list or linked list kung malakas ka
        return null;
    }

    // Reset password by email
    public boolean resetPassword(String email, String newPassword) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                u.setPassword(newPassword);
                return true;
            }
        }
        return false;
    }

  
    // TODO Add LinkedList<LoginAttempt> 
    // TODO Add Set String blockedUsers para timelock kasi brute forced attempts
}
