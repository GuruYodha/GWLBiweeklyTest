package com.digital.healthcare;
import com.digital.exceptions.AppointmentNotFoundException;
import com.digital.exceptions.DoctorNotAvailableException;
import com.digital.exceptions.MedicalRecordNotFoundException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class HealthCareMethods {
	private Scanner sc = new Scanner(System.in);
	private Map<String, Doctor> doctors = new HashMap<>();
	private Map<String, Patient> patients = new HashMap<>();
	private List<Appointment> appointments = new ArrayList<>();
	private Set<String> specializations = new HashSet<>();
	
	
    public void registerDoctor() {

        System.out.print("Doctor ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Specialization: ");
        String specialization = sc.nextLine();

        if (!specializations.add(specialization)) {
            throw new RuntimeException("Specialization must be unique.");
        }

        System.out.print("Experience: ");
        int experience = Integer.parseInt(sc.nextLine());

        Doctor doctor = new Doctor(id, name, email, specialization, experience);
        doctors.put(id, doctor);

        System.out.println("Doctor Registered Successfully.");
    }

 
    public void registerPatient() {

        System.out.print("Patient ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Patient patient = new Patient(id, name, email);
        patients.put(id, patient);

        System.out.println("Patient Registered Successfully.");
    }

   
    public void bookAppointment() {

        System.out.print("Appointment ID: ");
        String aid = sc.nextLine();

        System.out.print("Patient ID: ");
        String pid = sc.nextLine();

        System.out.print("Doctor ID: ");
        String did = sc.nextLine();

        Patient patient = patients.get(pid);
        Doctor doctor = doctors.get(did);

        if (patient == null || doctor == null)
            throw new IllegalArgumentException("Invalid Patient or Doctor ID.");

        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Time (HH:MM): ");
        LocalTime time = LocalTime.parse(sc.nextLine());

        boolean exists = appointments.stream()
                .anyMatch(a ->
                        a.getDoctor().getId().equals(did)
                                && a.getDate().equals(date)
                                && a.getTime().equals(time));

        if (exists)
            throw new DoctorNotAvailableException("Doctor already booked at this time.");

        Appointment appointment = new Appointment(aid, patient, doctor, date, time);
        appointments.add(appointment);

        System.out.println("Appointment Booked Successfully.");
    }

    
    public void addPrescription() {

        System.out.print("Appointment ID: ");
        String aid = sc.nextLine();

        Appointment appointment = appointments.stream()
                .filter(a -> a.getAppointmentId().equals(aid))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Appointment must exist before adding prescription."));

        System.out.print("Prescription ID: ");
        String pid = sc.nextLine();

        System.out.print("Number of Medicines: ");
        int count = Integer.parseInt(sc.nextLine());

        List<String> medicines = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            System.out.print("Medicine " + (i + 1) + ": ");
            medicines.add(sc.nextLine());
        }

        Prescription prescription =
                new Prescription(pid, medicines, LocalDate.now());

        appointment.getPatient().getPrescriptions().add(prescription);

        System.out.println("Prescription Added Successfully.");
    }

   
    public void viewAppointments() {
        appointments.forEach(System.out::println);
    }

   
    public void viewPrescriptions() {

        System.out.print("Enter Patient ID: ");
        String pid = sc.nextLine();

        Patient patient = patients.get(pid);

        if (patient == null)
            throw new RuntimeException("Patient not found.");

        patient.viewPrescriptions();
    }

    
    public void cancelAppointment() {

        System.out.print("Enter Appointment ID: ");
        String aid = sc.nextLine();

        System.out.print("Enter Patient ID (for verification): ");
        String pid = sc.nextLine();

        Appointment appointment = appointments.stream()
                .filter(a -> a.getAppointmentId().equals(aid))
                .findFirst()
                .orElseThrow(() ->
                        new AppointmentNotFoundException("Appointment not found."));

        
        if (!appointment.getPatient().getId().equals(pid)) {
            throw new AppointmentNotFoundException("You cannot cancel someone else's appointment.");
        }

        appointments.remove(appointment);

        System.out.println("Appointment Cancelled Successfully.");
    }
    public void viewMedicalHistory() {

		System.out.print("Enter Patient ID: ");
		String pid = sc.nextLine();

		Patient patient = patients.get(pid);
		System.out.println("Date of Visit:YYYY-MM-DD");
		LocalDate date = LocalDate.parse(sc.nextLine());
		
		if (patient == null)
			throw new MedicalRecordNotFoundException("Medical History not found.");

		System.out.println(new MedicalRecord(pid, date).getMedicalHistory());
	}
}


