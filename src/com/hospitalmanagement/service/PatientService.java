package com.hospitalmanagement.service;

import com.hospitalmanagement.model.Patient;

import java.util.ArrayList;
import com.hospitalmanagement.util.FileManager;

public class PatientService {

    private ArrayList<Patient> patients = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
        FileManager.savePatient(
                patient.toFileString()
        );
        System.out.println("Patient added successfully.");
    }

    public void viewAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        for (Patient patient : patients) {
            System.out.println(patient);
            System.out.println("----------------------------");
        }
    }
    public Patient searchPatientById(int patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId() == patientId) {
                return patient;
            }
        }

        return null;
    }
    public boolean deletePatientById(int patientId) {

        for (int i = 0; i < patients.size(); i++) {

            if (patients.get(i).getPatientId() == patientId) {

                patients.remove(i);

                return true;
            }
        }

        return false;
    }
    public ArrayList<Patient> getAllPatients() {
        return patients;
    }
    public void loadPatientsFromFile() {

        ArrayList<String> data =
                FileManager.loadPatients();

        for (String line : data) {

            String[] arr = line.split(",");

            Patient patient =
                    new Patient(
                            Integer.parseInt(arr[0]),
                            arr[1],
                            Integer.parseInt(arr[2]),
                            arr[3],
                            arr[4],
                            arr[5],
                            arr[6]
                    );

            patients.add(patient);
        }
        int maxId = 1000;

        for (Patient patient : patients) {
            if (patient.getPatientId() > maxId) {
                maxId = patient.getPatientId();
            }
        }

        Patient.setIdCounter(maxId + 1);
    }
    public boolean updatePatient(int patientId,
                                 String newName,
                                 String newDisease,
                                 String newPhone) {

        Patient patient =
                searchPatientById(patientId);

        if (patient == null) {
            return false;
        }

        patient.setName(newName);
        patient.setDisease(newDisease);
        patient.setPhoneNumber(newPhone);

        return true;
    }

}