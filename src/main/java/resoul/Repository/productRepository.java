package resoul.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import resoul.Models.productMaster;

@Repository
public interface productRepository extends MongoRepository<productMaster, String> {

}
