package resoul.Repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import resoul.Models.DepartmentMaster;

@Repository
public interface DepartmentRepository extends MongoRepository<DepartmentMaster, String>{

	List<DepartmentMaster> findByDepStatus(boolean s);
	DepartmentMaster findByDepId(String id);
	
	List<DepartmentMaster> findByDepName(String name);
}
