package com.example.JournalApp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class JournalAppApplication {
    static {
        System.setProperty("spring.data.mongodb.uri", "mongodb+srv://khushboo:khush " +
                "@cluster0.fs0zilt.mongodb.net/?appName=Cluster0");
    }

	public static void main(String[] args) {
		SpringApplication.run(JournalAppApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(MongoTemplate mongoTemplate) {
        return args -> {
            System.out.println("------------------------------------------");
            System.out.println("Connected to Database: " + mongoTemplate.getDb().getName());
            System.out.println("------------------------------------------");
        };
    }
//   @Bean
//    public PlatformTransactionManager transactionManager(MongoDatabaseFactory dbFactory) {
//        return new MongoTransactionManager(dbFactory);
//   }
}

//PlatformTransactionManager
//implemention
//MongoTransactionManager