package hospital;

public class Patient {
	private int pid;
	private String pname;
	private int page;
	private String preasonOfVisit;
	private String pgender;
	
	public Patient(String pname, int page, String preasonOfVisit, String pgender) {
		super();
		this.pname = pname;
		this.page = page;
		this.preasonOfVisit = preasonOfVisit;
		this.pgender = pgender;
	}
	
	public Patient(int pid, String pname, int page, String preasonOfVisit, String pgender) {
        this.pid = pid;
        this.pname = pname;
        this.page = page;
        this.preasonOfVisit = preasonOfVisit;
        this.pgender = pgender;
    }
	
	public String getPgender() {
		return pgender;
	}

	public int getPid() {
		return pid;
	}

	public String getPname() {
		return pname;
	}

	public int getPage() {
		return page;
	}

	public String getPreasonOfVisit() {
		return preasonOfVisit;
	}

	@Override
	public String toString() {
		return "Patient [pid=" + pid + ", pname=" + pname + ", page=" + page + ", preasonOfVisit=" + preasonOfVisit
				+ "]";
	}
	
}
