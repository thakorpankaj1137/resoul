package resoul.interfaces;

import java.util.List;

import resoul.Models.DepartmentMaster;

public interface DepartmentInterface {

	List<DepartmentMaster> GetList();
	List<DepartmentMaster> GetActiveList();
	String CreateAndSave(DepartmentMaster d);
	DepartmentMaster GetByDepId(String id);
	String DeleteDepartment(String id);
}
