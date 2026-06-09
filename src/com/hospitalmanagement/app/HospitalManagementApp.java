package com.hospitalmanagement.app;

import com.hospitalmanagement.model.Doctor;
import com.hospitalmanagement.model.Patient;
import com.hospitalmanagement.service.DoctorService;
import com.hospitalmanagement.service.PatientService;
import com.hospitalmanagement.model.Appointment;
import com.hospitalmanagement.service.AppointmentService;
import com.hospitalmanagement.service.BillingService;
import com.hospitalmanagement.util.FileManager;
import java.util.ArrayList;


import java.util.Scanner;

public class HospitalManagementApp {

    public static void main(String[] args) {

        FileManager.createFiles();

        Scanner sc = new Scanner(System.in);


        PatientService patientService = new PatientService();
        patientService.loadPatientsFromFile();
        DoctorService doctorService = new DoctorService();
        doctorService.loadDoctorsFromFile();
        AppointmentService appointmentService =
                new AppointmentService();
        BillingService billingService =
                new BillingService();

        int choice;

        do {

            System.out.println("\n===== SMART HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Search Doctor");
            System.out.println("7. Book Appointment");
            System.out.println("8. View Appointments");
            System.out.println("9. Generate Bill");
            System.out.println("10. View Bills");
            System.out.println("11. Dashboard");
            System.out.println("12. Delete Patient");
            System.out.println("13. Delete Doctor");
            System.out.println("14. Update Patient");
            System.out.println("0. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Gender : ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Blood Group : ");
                    String bloodGroup = sc.nextLine();

                    System.out.print("Enter Disease : ");
                    String disease = sc.nextLine();

                    System.out.print("Enter Phone Number : ");
                    String phone = sc.nextLine();

                    Patient patient = new Patient(
                            pname,
                            age,
                            gender,
                            bloodGroup,
                            disease,
                            phone
                    );

                    patientService.addPatient(patient);

                    break;

                case 2:

                    patientService.viewAllPatients();

                    break;

                case 3:

                    System.out.print("Enter Patient ID : ");
                    int patientId = sc.nextInt();

                    Patient foundPatient =
                            patientService.searchPatientById(patientId);

                    if (foundPatient != null) {
                        System.out.println(foundPatient);
                    } else {
                        System.out.println("Patient not found.");
                    }

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Doctor Name : ");
                    String dname = sc.nextLine();

                    System.out.print("Enter Specialization : ");
                    String specialization = sc.nextLine();

                    System.out.print("Enter Consultation Fee : ");
                    double fee = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Phone Number : ");
                    String dphone = sc.nextLine();

                    Doctor doctor =
                            new Doctor(dname, specialization, fee, dphone);

                    doctorService.addDoctor(doctor);

                    break;

                case 5:

                    doctorService.viewAllDoctors();

                    break;

                case 6:

                    System.out.print("Enter Doctor ID : ");
                    int doctorId = sc.nextInt();

                    Doctor foundDoctor =
                            doctorService.searchDoctorById(doctorId);

                    if (foundDoctor != null) {
                        System.out.println(foundDoctor);
                    } else {
                        System.out.println("Doctor not found.");
                    }

                    break;
                case 7:

                    System.out.print("Enter Patient ID : ");
                    int patientIdForAppointment = sc.nextInt();

                    System.out.print("Enter Doctor ID : ");
                    int doctorIdForAppointment = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Date (YYYY-MM-DD) : ");
                    String date = sc.nextLine();

                    System.out.print("Enter Time Slot : ");
                    String timeSlot = sc.nextLine();

                    Patient selectedPatient =
                            patientService.searchPatientById(patientIdForAppointment);

                    Doctor selectedDoctor =
                            doctorService.searchDoctorById(doctorIdForAppointment);

                    if (selectedPatient == null) {
                        System.out.println("Patient not found.");
                        break;
                    }

                    if (selectedDoctor == null) {
                        System.out.println("Doctor not found.");
                        break;
                    }

                    if (!appointmentService.isSlotAvailable(
                            doctorIdForAppointment,
                            date,
                            timeSlot)) {

                        System.out.println("Slot already booked.");
                        break;
                    }

                    Appointment appointment =
                            new Appointment(
                                    selectedPatient,
                                    selectedDoctor,
                                    date,
                                    timeSlot
                            );

                    appointmentService.addAppointment(appointment);

                    break;
                case 8:

                    appointmentService.viewAllAppointments();

                    break;
                case 9:

                    System.out.print("Enter Patient ID : ");
                    int billPatientId = sc.nextInt();

                    System.out.print("Enter Doctor ID : ");
                    int billDoctorId = sc.nextInt();

                    System.out.print("Enter Medicine Charges : ");
                    double medicineCharges = sc.nextDouble();

                    Patient billPatient =
                            patientService.searchPatientById(billPatientId);

                    Doctor billDoctor =
                            doctorService.searchDoctorById(billDoctorId);

                    if (billPatient == null) {
                        System.out.println("Patient not found.");
                        break;
                    }

                    if (billDoctor == null) {
                        System.out.println("Doctor not found.");
                        break;
                    }

                    billingService.generateBill(
                            billPatient,
                            billDoctor,
                            medicineCharges
                    );

                    break;
                case 10:

                    billingService.viewAllBills();

                    break;
                case 11:

                    System.out.println("\n===== DASHBOARD =====");

                    System.out.println(
                            "Total Patients : "
                                    + patientService.getAllPatients().size()
                    );

                    System.out.println(
                            "Total Doctors : "
                                    + doctorService.getAllDoctors().size()
                    );

                    System.out.println(
                            "Total Appointments : "
                                    + appointmentService.getAllAppointments().size()
                    );

                    System.out.println(
                            "Total Revenue : ₹"
                                    + billingService.getTotalRevenue()
                    );

                    break;
                case 12:

                    System.out.print("Enter Patient ID : ");

                    int deletePatientId = sc.nextInt();

                    boolean deleted =
                            patientService.deletePatientById(deletePatientId);

                    if (deleted) {

                        System.out.println(
                                "Patient deleted successfully."
                        );

                    } else {

                        System.out.println(
                                "Patient not found."
                        );
                    }

                    break;
                case 13:

                    System.out.print("Enter Doctor ID : ");

                    int deleteDoctorId = sc.nextInt();

                    boolean doctorDeleted =
                            doctorService.deleteDoctorById(deleteDoctorId);

                    if (doctorDeleted) {

                        System.out.println("Doctor deleted successfully.");

                    } else {

                        System.out.println("Doctor not found.");
                    }

                    break;
                case 14:

                    System.out.print("Enter Patient ID : ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Disease : ");
                    String newDisease = sc.nextLine();

                    System.out.print("Enter New Phone : ");
                    String newPhone = sc.nextLine();

                    boolean updated =
                            patientService.updatePatient(
                                    updateId,
                                    newName,
                                    newDisease,
                                    newPhone
                            );

                    if (updated) {

                        System.out.println(
                                "Patient updated successfully."
                        );

                    } else {

                        System.out.println(
                                "Patient not found."
                        );
                    }

                    break;


                case 0:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}