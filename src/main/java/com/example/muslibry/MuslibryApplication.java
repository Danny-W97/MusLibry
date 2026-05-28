package com.example.muslibry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.muslibry.model")
@EnableJpaRepositories("com.example.muslibry.repositories")
public class MuslibryApplication {

	public static void main(String[] args) {
		SpringApplication.run(MuslibryApplication.class, args);
	}

}
