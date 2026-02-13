package com.digital.healthcare;

import java.util.ArrayList;
import java.util.List;

public class Patient extends User {

    private List<MedicalRecord> medicalHistory = new ArrayList<>();
    private List<Prescription> prescriptions = new ArrayList<>();

    public Patient(String id, String name, String email) {
        super(id, name, email);
    }

    public List<MedicalRecord> getMedicalHistory() {
        return medicalHistory;
    }

    public List<Prescription> getPrescriptions() {
        return prescriptions;
    }

    public void viewAppointments(List<Appointment> appointments) {
        appointments.stream()
                .filter(a -> a.getPatient().getId().equals(getId()))
                .forEach(System.out::println);
    }

    public void viewPrescriptions() {
        prescriptions.forEach(System.out::println);
    }

    @Override
    public void displayDashboard() {
        System.out.println("Patient Dashboard");
    }
}
