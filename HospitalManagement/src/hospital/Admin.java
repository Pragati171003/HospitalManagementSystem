package hospital;

import java.util.List;
import java.util.Scanner;

public class Admin {

	public static void main(String[] args) {
		
		/*PatientRepository.createTable();
		
		PatientRepository reception = new PatientRepository();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter patient name:");
		String name = sc.nextLine();
		System.out.println("Enter patient age:");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter patient reason to visit:");
		String reason =sc.nextLine();
		System.out.println("Enter patient gender:");
		String gender = sc.nextLine();
		
		Patient p1 = new Patient("pragathi",21,"general checkup","female");
		reception.admitPatient(p1);
		
		Patient p2 = new Patient(name,age,reason,gender);
		reception.admitPatient(p2);
		
		//find patient
		System.out.println("Enter patient id to find them:");
		int patientId = sc.nextInt();
		sc.nextLine();
		Patient foundPatient = reception.findPatientById(patientId);
		System.out.println("Found: " + foundPatient);*/
		
		/*
		DoctorRepository.createDoctorTable();
		
		DoctorRepository ds = new DoctorRepository();
		Doctor d1 = new Doctor("John Smith","Orthology","jsmith@gmail.com","9678325718",true,"2015-10-13");
		ds.hireDoctor(d1);
		
		ds.hireDoctor(new Doctor("Dr. Alice Smith", "Cardiology", "alice.smith@hospital.com", "555-0101", true, "2022-08-15"));
        ds.hireDoctor(new Doctor("Dr. Bob Johnson", "Neurology", "bob.johnson@hospital.com", "555-0102", true, "2021-05-20"));
        ds.hireDoctor(new Doctor("Dr. Carol White", "Pediatrics", "carol.white@hospital.com", "555-0103", true, "2023-01-10"));
        ds.hireDoctor(new Doctor("Dr. David Green", "Cardiology", "david.green@hospital.com", "555-0104", true, "2020-11-30"));
        ds.hireDoctor(new Doctor("Dr. Eve Black", "Orthopedics", "eve.black@hospital.com", "555-0105", true, "2022-02-28"));
        ds.hireDoctor(new Doctor("Dr. Frank Hill", "Neurology", "frank.hill@hospital.com", "555-0106", false, "2019-07-19")); // Note: This one is already inactive
        ds.hireDoctor(new Doctor("Dr. Grace Hall", "Pediatrics", "grace.hall@hospital.com", "555-0107", true, "2023-09-01"));
        ds.hireDoctor(new Doctor("Dr. Henry King", "Cardiology", "henry.king@hospital.com", "555-0108", true, "2018-12-12"));
        ds.hireDoctor(new Doctor("Dr. Ivy Scott", "Orthopedics", "ivy.scott@hospital.com", "555-0109", true, "2021-08-22"));
        ds.hireDoctor(new Doctor("Dr. Jack Turner", "Dermatology", "jack.turner@hospital.com", "555-0110", true, "2023-06-05"));
		
		Doctor foundDoctor = ds.findDoctorById(3);
		System.out.println("FOUND DOCTOR");
		System.out.println(foundDoctor);
		
		List<Doctor> activeCardiologists = ds.findActiveDoctorsBySpecialization("Cardiology");
		System.out.println("ACTIVE CARDIOLOGISTS");
		for (Doctor doctor : activeCardiologists) {
		    System.out.println(doctor);
		}
		
		System.out.println("\nUpdating contact info for doctor...");
        ds.updateDoctorContactInfo(5, "e.black.new@hospital.com", "555-0199");
        System.out.println("After update: " + ds.findDoctorById(5));
		
        System.out.println("\n Deactivating doctor...");
        ds.deactivateDoctor(8);
        System.out.println("After deactivation: " + ds.findDoctorById(8));
		*/
		
		// appointments
        /*AppointmentRepository.createAppointmentTable();
        
        AppointmentRepository appointmentRepo = new AppointmentRepository();
        
        System.out.println("\nScheduling new appointments...");
        appointmentRepo.scheduleAppointment(new Appointment(1, 2, "2025-11-10")); 

        
        List<Appointment> doctorAppointments = appointmentRepo.findAppointmentsByDoctorId(1);
        if (!doctorAppointments.isEmpty()) {
            for (Appointment appt : doctorAppointments) {
                System.out.println(appt);
            }
        } else {
            System.out.println("No appointments found for Doctor ID.");
        }
        
        appointmentRepo.cancelAppointment(1); 
        System.out.println("\nAppointments for Doctor ID after cancellation:");
        List<Appointment> appointmentsAfterCancel = appointmentRepo.findAppointmentsByDoctorId(1);
        if (appointmentsAfterCancel.isEmpty()) {
            System.out.println("Verified: Appointment for Doctor ID has been cancelled.");
        }*/
        
        //medical records 
        MedicalRecordRepository recordRepo = new MedicalRecordRepository();
        recordRepo.createMedicalRecordTable();
        recordRepo.createMedicalRecord(new MedicalRecord(1, 1, "2025-11-10", "Annual Checkup", "Standard multivitamins"));
        recordRepo.createMedicalRecord(new MedicalRecord(1, 1, "2025-11-24", "Follow-up", "No issues found"));
        
        System.out.println("\n FINDING MEDICAL HISTORY FOR PATIENT (ID: 1)");
        List<MedicalRecord> patientHistory = recordRepo.findMedicalHistoryByPatientId(1);
        if (!patientHistory.isEmpty()) {
            for (MedicalRecord record : patientHistory) {
                System.out.println(record);
            }
        } else {
            System.out.println("No medical history found for Patient ID 1.");
        }

        System.out.println("\n UPDATING MEDICAL RECORD (ID: 2)");
        MedicalRecord updatedRecord = new MedicalRecord(2, 3, 3, "2025-11-12", "Influenza Type A", "Tamiflu");
        recordRepo.updateMedicalRecord(updatedRecord);

        System.out.println("\n FINDING MEDICAL HISTORY FOR PATIENT (ID: 3) AFTER UPDATE");
        List<MedicalRecord> updatedHistory = recordRepo.findMedicalHistoryByPatientId(3);
        if (!updatedHistory.isEmpty()) {
            System.out.println(updatedHistory.get(0));
        }
	}
}
