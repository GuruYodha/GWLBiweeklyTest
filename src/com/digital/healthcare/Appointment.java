package com.digital.healthcare;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {

    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDate date;
    private LocalTime time;

    public Appointment(String appointmentId, Patient patient,
                       Doctor doctor, LocalDate date, LocalTime time) {

        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Appointment date cannot be in the past.");
        }

        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
    }

    public String getAppointmentId() { return appointmentId; }

    public Patient getPatient() { return patient; }

    public Doctor getDoctor() { return doctor; }

    public LocalDate getDate() { return date; }

    public LocalTime getTime() { return time; }


    @Override
    public String toString() {
        return "Appointment ID: " + appointmentId +
                ", Patient: " + patient.getName() +
                ", Doctor: " + doctor.getName() +
                ", Date: " + date +
                ", Time: " + time;
    }
}
