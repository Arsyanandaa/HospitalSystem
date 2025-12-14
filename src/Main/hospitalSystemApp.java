package Main;

import util.DatabaseInitializer;
import view.LoginView;

import javax.swing.*;

public class hospitalSystemApp {
    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Initialize Database
        DatabaseInitializer.initialize();

        // Launch Application
        SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            loginView.setVisible(true);
        });
    }
}