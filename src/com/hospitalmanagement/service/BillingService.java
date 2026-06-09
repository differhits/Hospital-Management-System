package com.hospitalmanagement.service;

import com.hospitalmanagement.model.Bill;
import com.hospitalmanagement.model.Doctor;
import com.hospitalmanagement.model.Patient;
import com.hospitalmanagement.util.FileManager;

import java.util.ArrayList;

public class BillingService {

    private ArrayList<Bill> bills = new ArrayList<>();

    public void generateBill(Patient patient,
                             Doctor doctor,
                             double medicineCharges) {

        Bill bill =
                new Bill(
                        patient,
                        doctor,
                        medicineCharges
                );

        bills.add(bill);
        FileManager.saveBill(
                bill.toFileString()
        );

        System.out.println(bill);
    }

    public void viewAllBills() {

        if (bills.isEmpty()) {
            System.out.println("No bills found.");
            return;
        }

        for (Bill bill : bills) {

            System.out.println(bill);
            System.out.println("---------------------");
        }
    }

    public ArrayList<Bill> getAllBills() {
        return bills;
    }
    public double getTotalRevenue() {

        double revenue = 0;

        for (Bill bill : bills) {
            revenue += bill.getTotalAmount();
        }

        return revenue;
    }
}