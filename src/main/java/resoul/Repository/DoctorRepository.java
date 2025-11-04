package resoul.Repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import resoul.Models.DoctorMaster;

@Repository
public interface DoctorRepository extends MongoRepository<DoctorMaster, String> {

	List<DoctorMaster> findByDepId(String id);
	DoctorMaster findByDrId(String id);
}
