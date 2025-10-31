package hospital;

public class MedicalRecord {

    private int recordId;
    private int patientId;
    private int doctorId;
    private String visitDate;
    private String diagnosis;
    private String prescription;

    public MedicalRecord(int patientId, int doctorId, String visitDate, String diagnosis, String prescription) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.visitDate = visitDate;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
    }

    public MedicalRecord(int recordId, int patientId, int doctorId, String visitDate, String diagnosis, String prescription) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.visitDate = visitDate;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
    }

    public int getRecordId() {
        return recordId;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getVisitDate() {
        return visitDate;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getPrescription() {
        return prescription;
    }

    @Override
    public String toString() {
        return "MedicalRecord [recordId=" + recordId + ", patientId=" + patientId + ", doctorId=" + doctorId
                + ", visitDate=" + visitDate + ", diagnosis=" + diagnosis + ", prescription=" + prescription + "]";
    }
}