package resoul.Models;

import org.springframework.data.annotation.Id;

public class DoctorMaster {

	@Id
	private String drId;
	private String depId;
	private String drName;
	private String drContact;
	private String drQualification;
	
	private int drNewFees;
	private int drOldFees;
	private String drTime;
	private boolean drStatus;
	
	
	
	public DoctorMaster() {
		super();
		// TODO Auto-generated constructor stub
	}



	public DoctorMaster(String drId, String depId, String drName, String drContact, String drQualification,
			int drNewFees, int drOldFees, String drTime, boolean drStatus) {
		super();
		this.drId = drId;
		this.depId = depId;
		this.drName = drName;
		this.drContact = drContact;
		this.drQualification = drQualification;
		this.drNewFees = drNewFees;
		this.drOldFees = drOldFees;
		this.drTime = drTime;
		this.drStatus = drStatus;
	}



	public String getDrId() {
		return drId;
	}



	public void setDrId(String drId) {
		this.drId = drId;
	}



	public String getDepId() {
		return depId;
	}



	public void setDepId(String depId) {
		this.depId = depId;
	}



	public String getDrName() {
		return drName;
	}



	public void setDrName(String drName) {
		this.drName = drName;
	}



	public String getDrContact() {
		return drContact;
	}



	public void setDrContact(String drContact) {
		this.drContact = drContact;
	}



	public String getDrQualification() {
		return drQualification;
	}



	public void setDrQualification(String drQualification) {
		this.drQualification = drQualification;
	}



	public int getDrNewFees() {
		return drNewFees;
	}



	public void setDrNewFees(int drNewFees) {
		this.drNewFees = drNewFees;
	}



	public int getDrOldFees() {
		return drOldFees;
	}



	public void setDrOldFees(int drOldFees) {
		this.drOldFees = drOldFees;
	}



	public String getDrTime() {
		return drTime;
	}



	public void setDrTime(String drTime) {
		this.drTime = drTime;
	}



	public boolean isDrStatus() {
		return drStatus;
	}



	public void setDrStatus(boolean drStatus) {
		this.drStatus = drStatus;
	}


	

	
	
	
}
