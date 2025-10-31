package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AppointmentRepository {
	
	public static void createAppointmentTable() {
		String createAppTableSQL = "CREATE TABLE IF NOT EXISTS appointments ("
									+ "appointment_id INT PRIMARY KEY AUTO_INCREMENT,"
									+ "patient_id INT NOT NULL,"
									+ "doctor_id INT NOT NULL,"
									+ "appointment_date DATE NOT NULL,"
									+ "CONSTRAINT fk_patient "
									+ "FOREIGN KEY (patient_id)  REFERENCES patients(id),"
									+ "CONSTRAINT fk_doctor "
									+ "FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)"
									+ ");";
		
		try(Connection conn = DbConnection.getConnection();
			Statement stmt = conn.createStatement();){
			stmt.executeUpdate(createAppTableSQL);
			System.out.println("Table created successfully");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void scheduleAppointment(Appointment appointment) {
		String InsertAppointmentSQL = "INSERT INTO appointments(patient_id,doctor_id,appointment_date)"
										+ "VALUES (?,?,?);";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(InsertAppointmentSQL);){
			
			pstmt.setInt(1,appointment.getPatientId());
			pstmt.setInt(2,appointment.getDoctorId());
			pstmt.setString(3, appointment.getAppointmentDate());
			
			int n = pstmt.executeUpdate();
			if(n >=1) {
				System.out.println("Appointment is scheduled successfully.");
			}else {
				System.out.println("Appointment couldn't be scheduled.");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<Appointment> findAppointmentsByDoctorId(int doctorId){
		List<Appointment> appList = new ArrayList<>();
		String findSQL = "SELECT * FROM appointments WHERE doctor_id = ?";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(findSQL);){
			
			pstmt.setInt(1,doctorId);
			
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
				int appId = rs.getInt("appointment_id");
				int pId = rs.getInt("patient_id");
				int dId = rs.getInt("doctor_id");
				String date = rs.getString("appointment_date");
				appList.add(new Appointment(appId,pId,dId,date));
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return appList;	
	}
	
	public void cancelAppointment(int appointmentId) {
		String deleteSQL = "DELETE FROM appointments WHERE appointment_id = ?";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(deleteSQL);){
			
			pstmt.setInt(1, appointmentId);
			
			int n = pstmt.executeUpdate();
			if( n >= 1) {
				System.out.println("Appointment deleted successfully.");
			}else {
				System.out.println("Appointment is not deleted.");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
