package com.hospitalmanagement.service;

import com.hospitalmanagement.model.Appointment;
import com.hospitalmanagement.util.FileManager;

import java.util.ArrayList;

public class AppointmentService {

    private ArrayList<Appointment> appointments = new ArrayList<>();

    public void addAppointment(Appointment appointment) {

        appointments.add(appointment);
        FileManager.saveAppointment(
                appointment.toFileString()
        );
        System.out.println("Appointment booked successfully.");
    }

    public void viewAllAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Appointment appointment : appointments) {
            System.out.println(appointment);
            System.out.println("----------------------------");
        }
    }

    public ArrayList<Appointment> getAllAppointments() {
        return appointments;
    }
    public boolean isSlotAvailable(int doctorId,
                                   String date,
                                   String timeSlot) {

        for (Appointment appointment : appointments) {

            if (appointment.getDoctor().getDoctorId() == doctorId
                    && appointment.getDate().equalsIgnoreCase(date)
                    && appointment.getTimeSlot().equalsIgnoreCase(timeSlot)) {

                return false;
            }
        }

        return true;
    }
}