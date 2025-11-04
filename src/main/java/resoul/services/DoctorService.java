package resoul.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import resoul.Models.DoctorMaster;
import resoul.Repository.DoctorRepository;
import resoul.interfaces.DoctoreInterface;

@Service
public class DoctorService implements DoctoreInterface {
	
	@Autowired
	private DoctorRepository _dRepo;

	@Override
	public List<DoctorMaster> GetList() {
		List<DoctorMaster> result = _dRepo.findAll();
		return result;
	}

	@Override
	public List<DoctorMaster> GetListByDep(String depId) {
		List<DoctorMaster> result = _dRepo.findByDepId(depId);
		return result;
	}

	@Override
	public String CreateAndSave(DoctorMaster d) {
		String response="";
		try {
			DoctorMaster save = _dRepo.save(d);
			response="Success";
		}
		catch (Exception e) {
			response="Failed";
		}
		return response;
	}

	@Override
	public String Delete(String id) {
		String response="";
		try {
			DoctorMaster data = _dRepo.findByDrId(id);
			_dRepo.delete(data);
			response="Success";
		}
		catch (Exception e) {
			response="Failed";
		}
		return response;
	}

}
