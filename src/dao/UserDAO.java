package dao;

import java.util.HashMap;

import dto.User;

public class UserDAO {

    private static HashMap<String, User> users = new HashMap<>();

    // Add User
    public void addUser(User user) {
        users.put(user.getEmail(), user);
    }

    // Get User by Email
    public User getUser(String email) {
        return users.get(email);
    }

    // Check User Exists
    public boolean userExists(String email) {
        return users.containsKey(email);
    }

    // Delete User
    public void removeUser(String email) {
        users.remove(email);
    }

    // Get All Users
    public HashMap<String, User> getAllUsers() {
        return users;
    }
}