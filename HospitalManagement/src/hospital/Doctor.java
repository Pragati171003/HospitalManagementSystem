package hospital;

public class Doctor {
	private int doctor_id;
	private String fullname;
	private String specialization;
	private String email;
	private String phone_number;
	private boolean is_active;
	private String hire_date;
	
	public Doctor(int doctor_id, String fullname, String specialization, String email, String phone_number,
			boolean is_active, String hire_date) {
		super();
		this.doctor_id = doctor_id;
		this.fullname = fullname;
		this.specialization = specialization;
		this.email = email;
		this.phone_number = phone_number;
		this.is_active = is_active;
		this.hire_date = hire_date;
	}
	
	public Doctor( String fullname, String specialization, String email, String phone_number,
			boolean is_active, String hire_date) {
		super();
		this.fullname = fullname;
		this.specialization = specialization;
		this.email = email;
		this.phone_number = phone_number;
		this.is_active = is_active;
		this.hire_date = hire_date;
	}

	@Override
	public String toString() {
		return "Doctor [doctor_id=" + doctor_id + ", fullname=" + fullname + ", specialization=" + specialization
				+ ", email=" + email + ", phone_number=" + phone_number + ", is_active=" + is_active + ", hire_date="
				+ hire_date + "]";
	}

	public int getDoctor_id() {
		return doctor_id;
	}
	public String getFullname() {
		return fullname;
	}
	public String getSpecialization() {
		return specialization;
	}
	public String getEmail() {
		return email;
	}
	public String getPhone_number() {
		return phone_number;
	}
	public boolean isIs_active() {
		return is_active;
	}
	public String getHire_date() {
		return hire_date;
	}
		
}
