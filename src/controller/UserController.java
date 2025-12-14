package controller;

import model.User;
import model.UserManager;
import util.Database;

public class UserController {
    private UserManager userManager;

    public UserController() {
        this.userManager = Database.getInstance().getUserManager();
    }

    public User login(String username, String password) {
        return userManager.authenticate(username, password);
    }

    public boolean register(String username, String password, String role) {
        return userManager.registerUser(username, password, role);
    }

    public boolean validateCredentials(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        if (password == null || password.trim().isEmpty()) {
            return false;
        }
        return true;
    }
}