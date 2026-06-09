package com.hospitalmanagement.model;

public class Patient {

    private static int idCounter = 1001;

    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String bloodGroup;
    private String disease;
    private String phoneNumber;

    public Patient(String name, int age, String gender,
                   String bloodGroup, String disease, String phoneNumber) {

        this.patientId = idCounter++;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.disease = disease;
        this.phoneNumber = phoneNumber;
    }
    public Patient(int patientId,
                   String name,
                   int age,
                   String gender,
                   String bloodGroup,
                   String disease,
                   String phoneNumber) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.disease = disease;
        this.phoneNumber = phoneNumber;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Patient ID : " + patientId +
                "\nName : " + name +
                "\nAge : " + age +
                "\nGender : " + gender +
                "\nBlood Group : " + bloodGroup +
                "\nDisease : " + disease +
                "\nPhone : " + phoneNumber;
    }
    public String toFileString() {

        return patientId + "," +
                name + "," +
                age + "," +
                gender + "," +
                bloodGroup + "," +
                disease + "," +
                phoneNumber;
    }
    public static void setIdCounter(int id) {
        idCounter = id;
    }
}