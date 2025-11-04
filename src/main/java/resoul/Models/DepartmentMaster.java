package resoul.Models;

import org.springframework.data.annotation.Id;

public class DepartmentMaster {

	@Id
	private String depId;
	private String depName;
	private boolean depStatus;
	
	
	
	public DepartmentMaster() {
		super();
		// TODO Auto-generated constructor stub
	}



	public DepartmentMaster(String depId, String depName, boolean depStatus) {
		super();
		this.depId = depId;
		this.depName = depName;
		this.depStatus = depStatus;
	}



	public String getDepId() {
		return depId;
	}



	public void setDepId(String depId) {
		this.depId = depId;
	}



	public String getDepName() {
		return depName;
	}



	public void setDepName(String depName) {
		this.depName = depName;
	}



	public boolean isDepStatus() {
		return depStatus;
	}



	public void setDepStatus(boolean depStatus) {
		this.depStatus = depStatus;
	}
	
	
	
	
	
}
