package hospital;

public class Appointment {
	private int appointmentId;
	private int patientId;
	private int doctorId;
	private String appointmentDate;
	public Appointment(int appointmentId, int patientId, int doctorId, String appointmentDate) {
		super();
		this.appointmentId = appointmentId;
		this.patientId = patientId;
		this.doctorId = doctorId;
		this.appointmentDate = appointmentDate;
	}
	public Appointment( int patientId, int doctorId, String appointmentDate) {
		super();
		this.patientId = patientId;
		this.doctorId = doctorId;
		this.appointmentDate = appointmentDate;
	}
	
	public int getAppointmentId() {
		return appointmentId;
	}

	public int getPatientId() {
		return patientId;
	}

	public int getDoctorId() {
		return doctorId;
	}

	public String getAppointmentDate() {
		return appointmentDate;
	}
	
	@Override
	public String toString() {
		return "Appointment [appointmentId=" + appointmentId + ", patientId=" + patientId + ", doctorId=" + doctorId
				+ ", appointmentDate=" + appointmentDate + "]";
	}
	
}
