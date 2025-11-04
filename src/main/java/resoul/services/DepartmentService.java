package resoul.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import resoul.Models.DepartmentMaster;
import resoul.Repository.DepartmentRepository;
import resoul.interfaces.DepartmentInterface;

@Service
public class DepartmentService implements DepartmentInterface {

	@Autowired
	private DepartmentRepository _depRepo;
	
	@Override
	public List<DepartmentMaster> GetList() {
		List<DepartmentMaster> result = _depRepo.findAll();
		return result;
	}

	@Override
	public List<DepartmentMaster> GetActiveList() {
		List<DepartmentMaster> result = _depRepo.findByDepStatus(true);
		return result;
	}

	@Override
	public String CreateAndSave(DepartmentMaster d) {
		String response="";
		try {
			int size = _depRepo.findByDepName(d.getDepName()).size();
			
			if(size==0) {
				d.setDepStatus(true);
				DepartmentMaster save = _depRepo.save(d);
				response="Success";	
			}
			else {
				
				DepartmentMaster nameData = _depRepo.findByDepName(d.getDepName()).getFirst();
				if(nameData.getDepId().equals(d.getDepId()))
				{
					DepartmentMaster save = _depRepo.save(d);
					response="Success";
				}
				else {
					response="Department name is already exist";	
				}
				
			}
			
		}
		catch (Exception e) {
			response="Failed";
		}
		return response;
	}

	@Override
	public DepartmentMaster GetByDepId(String id) {
		DepartmentMaster data = _depRepo.findByDepId(id);
		return data;
	}

	@Override
	public String DeleteDepartment(String id) {
		String response="";
		try {
			DepartmentMaster data = _depRepo.findByDepId(id);
			_depRepo.delete(data);
			response="Success";
		}
		catch (Exception e) {
			response="Failed";
		}
		return response;
	}
	
	

}
