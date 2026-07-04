package service;

import dao.UserDAO;
import dto.User;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    // Register User
    public boolean register(User user) {

        if (userDAO.userExists(user.getEmail())) {
            return false;
        }

        userDAO.addUser(user);
        return true;
    }

    // Login
    public User login(String email, String password) {

        User user = userDAO.getUser(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    // View Profile
    public User viewProfile(String email) {
        return userDAO.getUser(email);
    }

    // Change Password
    public boolean changePassword(String email,
                                  String oldPassword,
                                  String newPassword) {

        User user = userDAO.getUser(email);

        if (user != null &&
                user.getPassword().equals(oldPassword)) {

            user.setPassword(newPassword);
            return true;
        }

        return false;
    }

    // Forgot Password
    public boolean forgotPassword(String email,
                                  String securityAnswer,
                                  String newPassword) {

        User user = userDAO.getUser(email);

        if (user != null &&
                user.getSecurityAnswer().equalsIgnoreCase(securityAnswer)) {

            user.setPassword(newPassword);
            return true;
        }

        return false;
    }
}