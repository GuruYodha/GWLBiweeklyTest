package com.digital.healthcare;

import java.util.Map;

public class Admin extends User {

    public Admin(String id, String name, String email) {
        super(id, name, email);
    }

    public void addDoctor(Doctor doctor, Map<String, Doctor> doctors) {
        doctors.put(doctor.getId(), doctor);
    }

    public void removeDoctor(String doctorId, Map<String, Doctor> doctors) {
        doctors.remove(doctorId);
    }

    @Override
    public void displayDashboard() {
        System.out.println("Admin Dashboard");
    }
}
