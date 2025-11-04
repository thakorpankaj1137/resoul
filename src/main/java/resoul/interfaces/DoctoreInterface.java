package resoul.interfaces;

import java.util.List;

import resoul.Models.DoctorMaster;

public interface DoctoreInterface {
	
	List<DoctorMaster> GetList();
	List<DoctorMaster> GetListByDep(String depId);
	String CreateAndSave(DoctorMaster d);
	String Delete(String id);
	

}
