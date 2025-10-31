package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DoctorRepository {
	public static void createDoctorTable() {
		String createTableSQL = "CREATE TABLE IF NOT EXISTS doctors ("
				+ "doctor_id       INT PRIMARY KEY AUTO_INCREMENT,"
			    + "fullname        VARCHAR(100) NOT NULL,"
			    + "specialization  VARCHAR(100) NOT NULL,"
			    + "email           VARCHAR(100) NOT NULL UNIQUE,"
			    + "phone_number    VARCHAR(20),"
			    + "is_active       BOOLEAN DEFAULT true,"
			    + "hire_date       DATE NOT NULL);";
		
		try(Connection conn = DbConnection.getConnection();
				Statement stmt = conn.createStatement()){
			
				stmt.executeUpdate(createTableSQL);
				System.out.println("Table created successfully");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void hireDoctor(Doctor doctor) {
		String hireSQL = "INSERT INTO doctors(fullname,specialization,email,phone_number,is_active,hire_date)"
				+ "VALUES (?,?,?,?,?,?);";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(hireSQL);){
			
			pstmt.setString(1,doctor.getFullname());
			pstmt.setString(2,doctor.getSpecialization());
			pstmt.setString(3, doctor.getEmail());
			pstmt.setString(4, doctor.getPhone_number());
			pstmt.setBoolean(5, doctor.isIs_active());
			pstmt.setString(6, doctor.getHire_date());
			
			int n = pstmt.executeUpdate();
			if(n >= 1) {
				System.out.println("Data is inserted into doctors successfully.");
			}
			else {
				System.out.println("Data is not inserted into doctors.");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public Doctor findDoctorById(int doctorId) {
		Doctor doctor = null;
		String findDoctorSQL = "SELECT * FROM doctors WHERE doctor_id= ?;";
		
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(findDoctorSQL);){
			
			pstmt.setInt(1, doctorId);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				int id = rs.getInt("doctor_id");
				String name = rs.getString("fullname");
				String spec = rs.getString("specialization");
				String gmail = rs.getString("email");
				String number = rs.getString("phone_number");
				boolean isactive = rs.getBoolean("is_active");
				String hireDate = rs.getString("hire_date");
				doctor = new Doctor(id,name,spec,gmail,number,isactive,hireDate);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return doctor;
	}
	public List<Doctor> findActiveDoctorsBySpecialization(String specialization){
		Doctor doctor = null;
		List<Doctor> doctorList = new ArrayList<>(); 
		String atciveDoctorsSQL = "SELECT * FROM doctors WHERE specialization =? AND is_active = true;";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(atciveDoctorsSQL);){
			
			pstmt.setString(1, specialization);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				int id = rs.getInt("doctor_id");
                String name = rs.getString("fullname");
                String spec = rs.getString("specialization");
                String gmail = rs.getString("email");
                String number = rs.getString("phone_number");
                boolean isactive = rs.getBoolean("is_active");
                String hireDate = rs.getString("hire_date");
				doctor = new Doctor(id,name,spec,gmail,number,isactive,hireDate);
				doctorList.add(doctor);
			}
		}catch(SQLException e) {
			e.printStackTrace();

		}
		return doctorList;
	}
	
	public void updateDoctorContactInfo(int doctorId, String newEmail, String newPhone) {
		String updateInfoSQL = "UPDATE doctors SET email = ? , phone_number = ? WHERE doctor_id = ?";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareCall(updateInfoSQL);){
			
			pstmt.setString(1,newEmail);
			pstmt.setString(2, newPhone);
			pstmt.setInt(3, doctorId);
			
			int n = pstmt.executeUpdate();
			if(n >= 1) {
				System.out.println("Contact Information is Updated Successfully.");
			}else {
				System.out.println("Contact Information is not Updated.");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void deactivateDoctor(int doctorId) {
		String deactivateSQL = "UPDATE doctors SET is_active = ? WHERE doctor_id = ?";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(deactivateSQL);){
			
			pstmt.setBoolean(1,false);
			pstmt.setInt(2, doctorId);
			
			int n = pstmt.executeUpdate();
			if(n >= 1) {
				System.out.println("Doctor is deactivated successfully");
			}else {
				System.out.println("Deactivating doctor is not successfull.");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

