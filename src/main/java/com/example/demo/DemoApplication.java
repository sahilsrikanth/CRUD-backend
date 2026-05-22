package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(TweetRepository repository) {
		return args -> {
			repository.save(new Tweet("alice", "Welcome to Mini Twitter!"));
			repository.save(new Tweet("bob", "This is a simple tweet CRUD demo."));
		};
	}
}
