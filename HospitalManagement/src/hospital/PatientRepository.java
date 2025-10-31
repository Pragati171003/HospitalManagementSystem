package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PatientRepository {
	public static void createTable() {
		String createTableSQL = "CREATE TABLE IF NOT EXISTS patients ("
			    + "id INT PRIMARY KEY AUTO_INCREMENT, "
			    + "name VARCHAR(50) NOT NULL, "
			    + "age INT, "
			    + "reason_of_visit VARCHAR(250) NOT NULL, "
			    + "gender VARCHAR(10) NOT NULL"
			    + ");";

		
		try(Connection conn = DbConnection.getConnection();
				Statement stmt = conn.createStatement()){
			
				stmt.executeUpdate(createTableSQL);
				System.out.println("Table created successfully");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public void admitPatient(Patient patient) {
		String admitSQL = "INSERT INTO patients(name, age, reason_of_visit, gender) VALUES (?, ?, ?, ?);";
		
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(admitSQL)){
			
			pstmt.setString(1, patient.getPname());
            pstmt.setInt(2, patient.getPage());      
            pstmt.setString(3, patient.getPreasonOfVisit());
            pstmt.setString(4, patient.getPgender());
			int n = pstmt.executeUpdate();
			if(n >= 1) {
				System.out.println("Patient admission is successfull.");
			}
			else {
				System.out.println("Patient admission is not successfull.");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public Patient findPatientById(int patientId) {
		Patient patient = null;
		String findPatientSQL = "SELECT * FROM patients WHERE id = ?";
		try(Connection conn = DbConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(findPatientSQL)){
			pstmt.setInt(1,patientId);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String reason = rs.getString("reason_of_visit");
                String gender = rs.getString("gender");
                patient = new Patient(id, name, age, reason,gender);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return patient;
	}
}
