package com.securewatch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
@SpringBootApplication
public class SecurewatchApplication {
    @Bean
    CommandLineRunner checkMongo(MongoTemplate mongoTemplate) {
        return args -> {
            System.out.println("Connected Database: " + mongoTemplate.getDb().getName());
            System.out.println("Collections: " + mongoTemplate.getDb().listCollectionNames().into(new java.util.ArrayList<>()));
        };
    }
	public static void main(String[] args) {
		SpringApplication.run(SecurewatchApplication.class, args);


	}

}
