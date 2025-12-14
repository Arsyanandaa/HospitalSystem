package model;

import java.util.HashMap;
import java.util.Map;

public class UserManager {
    private Map<String, User> users;

    public UserManager() {
        this.users = new HashMap<>();
        initializeDefaultUsers();
    }

    private void initializeDefaultUsers() {
        users.put("admin", new User("admin", "admin123", "Administrator"));
        users.put("doctor", new User("doctor", "doctor123", "Doctor"));
        users.put("nurse", new User("nurse", "nurse123", "Nurse"));
    }

    public User authenticate(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public boolean registerUser(String username, String password, String role) {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, new User(username, password, role));
        return true;
    }
}