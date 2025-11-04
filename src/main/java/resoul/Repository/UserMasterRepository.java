package resoul.Repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import resoul.Models.UserMaster;

@Repository
public interface UserMasterRepository extends MongoRepository<UserMaster, String> {

	UserMaster findByUsrId(String id);
	List<UserMaster> findByUsrEmail(String email);
	UserMaster findByUsrEmailAndUsrPassword(String a,String b);
}
