package util;

public class DatabaseInitializer {
    public static void initialize() {
        Database.getInstance();
        System.out.println("Database initialized successfully!");
    }
}