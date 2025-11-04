package resoul.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

@Configuration
@EnableMongoRepositories(basePackages = "resoul.Repository")
public class resoulConfig {
	
	@Bean
	public MongoClient mongoClient() {
	System.out.println("Step 1");
	String MongoUrl = "mongodb+srv://pt1188331:panku%402440@cluster0.swui6ba.mongodb.net";
	return MongoClients.create(MongoUrl);
	
	}
	@Bean
	public MongoTemplate mongoTemplate (MongoClient mongoClient) {
		System.out.println("Step 2");
		return new MongoTemplate(mongoClient, "resoulDB");
	}
}
