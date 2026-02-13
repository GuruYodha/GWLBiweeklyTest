package com.digital.healthcare;

import java.util.List;

public class Doctor extends User {

    private String specialization;
    private int experience;

    public Doctor(String id, String name, String email,
                  String specialization, int experience) {
        super(id, name, email);
        this.specialization = specialization;
        this.experience = experience;
    }

    public String getSpecialization() { return specialization; }

    public int getExperience() { return experience; }

    public void viewAppointments(List<Appointment> appointments) {
        appointments.stream()
                .filter(a -> a.getDoctor().getId().equals(getId()))
                .forEach(System.out::println);
    }

    public void addPrescription(Patient patient, Prescription prescription) {
        patient.getPrescriptions().add(prescription);
    }

    @Override
    public void displayDashboard() {
        System.out.println("Doctor Dashboard");
    }
}
