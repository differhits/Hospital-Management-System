package com.hospitalmanagement.util;

import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;


public class FileManager {

    public static void createFiles() {

        try {

            File patientFile = new File("patients.txt");
            File doctorFile = new File("doctors.txt");
            File appointmentFile = new File("appointments.txt");
            File billFile = new File("bills.txt");

            patientFile.createNewFile();
            doctorFile.createNewFile();
            appointmentFile.createNewFile();
            billFile.createNewFile();

        } catch (IOException e) {
            System.out.println("Error creating files.");
        }
    }
    public static void savePatient(String data) {

        try {

            FileWriter writer =
                    new FileWriter("patients.txt", true);

            writer.write(data + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error saving patient."
            );
        }
    }
    public static ArrayList<String> loadPatients() {

        ArrayList<String> patientData = new ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("patients.txt")
                    );

            String line;

            while ((line = reader.readLine()) != null) {
                patientData.add(line);
            }

            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "Error loading patients."
            );
        }

        return patientData;
    }
    public static void saveDoctor(String data) {

        try {

            FileWriter writer =
                    new FileWriter("doctors.txt", true);

            writer.write(data + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving doctor.");
        }
    }
    public static ArrayList<String> loadDoctors() {

        ArrayList<String> doctorData = new ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("doctors.txt")
                    );

            String line;

            while ((line = reader.readLine()) != null) {
                doctorData.add(line);
            }

            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "Error loading doctors."
            );
        }

        return doctorData;
    }
    public static void saveAppointment(String data) {

        try {

            FileWriter writer =
                    new FileWriter("appointments.txt", true);

            writer.write(data + "\n");

            writer.close();

        } catch (Exception e) {

            System.out.println("Error saving appointment.");
        }
    }
    public static void saveBill(String data) {

        try {

            FileWriter writer =
                    new FileWriter("bills.txt", true);

            writer.write(data + "\n");

            writer.close();

        } catch (Exception e) {

            System.out.println("Error saving bill.");
        }
    }
}