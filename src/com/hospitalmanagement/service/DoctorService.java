package com.hospitalmanagement.service;

import com.hospitalmanagement.model.Doctor;

import java.util.ArrayList;
import com.hospitalmanagement.util.FileManager;

public class DoctorService {

    private ArrayList<Doctor> doctors = new ArrayList<>();

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        FileManager.saveDoctor(
                doctor.toFileString()
        );
        System.out.println("Doctor added successfully.");
    }

    public void viewAllDoctors() {

        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }

        for (Doctor doctor : doctors) {
            System.out.println(doctor);
            System.out.println("----------------------------");
        }
    }

    public Doctor searchDoctorById(int doctorId) {

        for (Doctor doctor : doctors) {

            if (doctor.getDoctorId() == doctorId) {
                return doctor;
            }
        }

        return null;
    }

    public ArrayList<Doctor> getAllDoctors() {
        return doctors;
    }
    public void loadDoctorsFromFile() {

        ArrayList<String> data =
                FileManager.loadDoctors();

        for (String line : data) {

            String[] arr = line.split(",");

            Doctor doctor =
                    new Doctor(
                            Integer.parseInt(arr[0]),
                            arr[1],
                            arr[2],
                            Double.parseDouble(arr[3]),
                            arr[4]
                    );

            doctors.add(doctor);
        }
        int maxId = 500;

        for (Doctor doctor : doctors) {
            if (doctor.getDoctorId() > maxId) {
                maxId = doctor.getDoctorId();
            }
        }

        Doctor.setIdCounter(maxId + 1);
    }
    public boolean deleteDoctorById(int doctorId) {

        for (int i = 0; i < doctors.size(); i++) {

            if (doctors.get(i).getDoctorId() == doctorId) {

                doctors.remove(i);

                return true;
            }
        }

        return false;
    }
}