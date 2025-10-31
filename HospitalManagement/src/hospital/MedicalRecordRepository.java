package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordRepository {

    public static void createMedicalRecordTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS medical_records ("
                + "record_id INT PRIMARY KEY AUTO_INCREMENT,"
                + "patient_id INT NOT NULL,"
                + "doctor_id INT NOT NULL,"
                + "visit_date DATE NOT NULL,"
                + "diagnosis TEXT,"        
                + "prescription TEXT,"     
                + "CONSTRAINT fk_record_patient FOREIGN KEY (patient_id) REFERENCES patients(id),"
                + "CONSTRAINT fk_record_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)"
                + ");";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            System.out.println("Medical records table created successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void createMedicalRecord(MedicalRecord record) {
        String insertSQL = "INSERT INTO medical_records(patient_id, doctor_id, visit_date, diagnosis, prescription) "
                         + "VALUES (?, ?, ?, ?, ?);";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setInt(1, record.getPatientId());
            pstmt.setInt(2, record.getDoctorId());
            pstmt.setString(3, record.getVisitDate());
            pstmt.setString(4, record.getDiagnosis());
            pstmt.setString(5, record.getPrescription());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("A new medical record was created successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<MedicalRecord> findMedicalHistoryByPatientId(int patientId) {
        List<MedicalRecord> history = new ArrayList<>();
        String sql = "SELECT * FROM medical_records WHERE patient_id = ? ORDER BY visit_date DESC;";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                history.add(new MedicalRecord(
                    rs.getInt("record_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getString("visit_date"),
                    rs.getString("diagnosis"),
                    rs.getString("prescription")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return history;
    }
    
    public void updateMedicalRecord(MedicalRecord record) {
        String sql = "UPDATE medical_records SET diagnosis = ?, prescription = ? WHERE record_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, record.getDiagnosis());
            pstmt.setString(2, record.getPrescription());
            pstmt.setInt(3, record.getRecordId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Medical record " + record.getRecordId() + " was updated successfully.");
            } else {
                System.out.println("Could not find medical record with ID " + record.getRecordId() + " to update.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}