package controller;

import model.Patient;
import model.PatientManager;
import util.Database;

import java.util.List;

public class PatientController {
    private PatientManager patientManager;

    public PatientController() {
        this.patientManager = Database.getInstance().getPatientManager();
    }

    public Patient addPatient(String name, int age, String gender, String address,
                              String phoneNumber, String disease, String doctorAssigned) {
        return patientManager.createPatient(name, age, gender, address,
                phoneNumber, disease, doctorAssigned);
    }

    public boolean updatePatient(int id, String name, int age, String gender,
                                 String address, String phoneNumber, String disease,
                                 String doctorAssigned) {
        return patientManager.updatePatient(id, name, age, gender, address,
                phoneNumber, disease, doctorAssigned);
    }

    public boolean deletePatient(int id) {
        return patientManager.deletePatient(id);
    }

    public Patient getPatient(int id) {
        return patientManager.getPatientById(id);
    }

    public List<Patient> getAllPatients() {
        return patientManager.getAllPatients();
    }

    public int getTotalPatients() {
        return patientManager.getAllPatients().size();
    }
}