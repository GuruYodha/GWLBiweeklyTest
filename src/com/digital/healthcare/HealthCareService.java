package com.digital.healthcare;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class HealthCareService {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Bismillah Digital Healthcare Platform\n");
        System.out.println("Enter you Admin Credentials to Access the System:");
        
        while(true) {
        System.out.println("Enter Admin Username:");
        String username = sc.nextLine();
        System.out.println("Enter Admin Password:");
        String userId = sc.nextLine();
        if(userId.equals("guru69")&& username.equals("guru")) {
			System.out.println("Login Successful.");
			HealthCareService hcs = new HealthCareService();
	        hcs.registration();
	        break;
		} else {
			System.out.println("Invalid Credentials. Try again...\n");
			continue;
		}
        }
    }

    public void registration() {
    		HealthCareMethods hcm = new HealthCareMethods();
        while (true) {

            System.out.println("\n=== Digital Healthcare Platform ===");
            System.out.println("1. Register Doctor");
            System.out.println("2. Register Patient");
            System.out.println("3. Book Appointment");
            System.out.println("4. Add Prescription");
            System.out.println("5. View Appointments");
            System.out.println("6. View Prescriptions");
            System.out.println("7. Cancel Appointment");
            System.out.println("8. View Medical History");
            System.out.println("9. Exit");

            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {

                    case 1: hcm.registerDoctor(); break;
                    case 2: hcm.registerPatient(); break;
                    case 3: hcm.bookAppointment(); break;
                    case 4: hcm.addPrescription(); break;
                    case 5: hcm.viewAppointments(); break;
                    case 6: hcm.viewPrescriptions(); break;
                    case 7: hcm.cancelAppointment(); break;
                    case 8: hcm.viewMedicalHistory(); break;
                    case 9:
                        System.out.println("System Exiting...");
                        return;
                    default:
                        System.out.println("Invalid Choice.");
                }

            } catch (Exception e) {
                System.out.println("Error: "+ e.getMessage());
            }
        }
    }
}
    

    