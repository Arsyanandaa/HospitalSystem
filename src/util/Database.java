package util;

import model.PatientManager;
import model.UserManager;

public class Database {
    private static Database instance;
    private PatientManager patientManager;
    private UserManager userManager;

    private Database() {
        this.patientManager = new PatientManager();
        this.userManager = new UserManager();
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public PatientManager getPatientManager() {
        return patientManager;
    }

    public UserManager getUserManager() {
        return userManager;
    }
}