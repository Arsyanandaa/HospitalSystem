package model;

import java.util.ArrayList;
import java.util.List;

public class PatientManager {
    private List<Patient> patients;
    private int nextId;

    public PatientManager() {
        this.patients = new ArrayList<>();
        this.nextId = 1;
        initializeSampleData();
    }

    private void initializeSampleData() {
        addPatient(new Patient(nextId++, "Ahmad Rizki", 35, "Laki-laki",
                "Jl. Merdeka No. 10, Malang", "081234567890", "Demam Tinggi", "Dr. Sarah"));
        addPatient(new Patient(nextId++, "Siti Nurhaliza", 28, "Perempuan",
                "Jl. Sudirman No. 25, Malang", "082345678901", "Diabetes", "Dr. Budi"));
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public Patient createPatient(String name, int age, String gender, String address,
                                 String phoneNumber, String disease, String doctorAssigned) {
        Patient patient = new Patient(nextId++, name, age, gender, address,
                phoneNumber, disease, doctorAssigned);
        patients.add(patient);
        return patient;
    }

    public boolean updatePatient(int id, String name, int age, String gender,
                                 String address, String phoneNumber, String disease,
                                 String doctorAssigned) {
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                patient.setName(name);
                patient.setAge(age);
                patient.setGender(gender);
                patient.setAddress(address);
                patient.setPhoneNumber(phoneNumber);
                patient.setDisease(disease);
                patient.setDoctorAssigned(doctorAssigned);
                return true;
            }
        }
        return false;
    }

    public boolean deletePatient(int id) {
        return patients.removeIf(patient -> patient.getId() == id);
    }

    public Patient getPatientById(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                return patient;
            }
        }
        return null;
    }

    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients);
    }

    public int getNextId() {
        return nextId;
    }
}