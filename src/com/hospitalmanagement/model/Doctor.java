package com.hospitalmanagement.model;

public class Doctor {

    private static int idCounter = 501;

    private int doctorId;
    private String name;
    private String specialization;
    private double consultationFee;
    private String phoneNumber;

    public Doctor(String name, String specialization,
                  double consultationFee, String phoneNumber) {

        this.doctorId = idCounter++;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.phoneNumber = phoneNumber;
    }
    public Doctor(int doctorId,
                  String name,
                  String specialization,
                  double consultationFee,
                  String phoneNumber) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.phoneNumber = phoneNumber;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public String toString() {
        return "Doctor ID : " + doctorId +
                "\nName : " + name +
                "\nSpecialization : " + specialization +
                "\nConsultation Fee : ₹" + consultationFee +
                "\nPhone : " + phoneNumber;
    }
    public String toFileString() {

        return doctorId + "," +
                name + "," +
                specialization + "," +
                consultationFee + "," +
                phoneNumber;
    }
    public static void setIdCounter(int id) {
        idCounter = id;
    }
}