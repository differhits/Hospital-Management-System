package com.hospitalmanagement.model;

public class Appointment {

    private static int idCounter = 2001;

    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String date;
    private String timeSlot;

    public Appointment(Patient patient, Doctor doctor,
                       String date, String timeSlot) {

        this.appointmentId = idCounter++;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.timeSlot = timeSlot;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getDate() {
        return date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    @Override
    public String toString() {
        return "\nAppointment ID : " + appointmentId +
                "\nPatient : " + patient.getName() +
                "\nDoctor : " + doctor.getName() +
                "\nDate : " + date +
                "\nTime Slot : " + timeSlot;
    }
    public String toFileString() {

        return patient.getPatientId() + "," +
                doctor.getDoctorId() + "," +
                date;
    }
}