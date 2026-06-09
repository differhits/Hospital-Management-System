package com.hospitalmanagement.model;

public class Bill {

    private static int billCounter = 3001;

    private int billId;
    private Patient patient;
    private Doctor doctor;

    private double consultationFee;
    private double medicineCharges;
    private double totalAmount;

    public Bill(Patient patient,
                Doctor doctor,
                double medicineCharges) {

        this.billId = billCounter++;

        this.patient = patient;
        this.doctor = doctor;

        this.consultationFee = doctor.getConsultationFee();
        this.medicineCharges = medicineCharges;

        this.totalAmount =
                consultationFee + medicineCharges;
    }

    public double getTotalAmount() {
        return totalAmount;
    }


    @Override
    public String toString() {

        return "\n===== BILL =====" +
                "\nBill ID : " + billId +
                "\nPatient : " + patient.getName() +
                "\nDoctor : " + doctor.getName() +
                "\nConsultation Fee : ₹" + consultationFee +
                "\nMedicine Charges : ₹" + medicineCharges +
                "\nTotal Amount : ₹" + totalAmount;
    }
    public String toFileString() {

        return patient.getPatientId() + "," +
                doctor.getDoctorId() + "," +
                consultationFee + "," +
                medicineCharges + "," +
                totalAmount;
    }
}