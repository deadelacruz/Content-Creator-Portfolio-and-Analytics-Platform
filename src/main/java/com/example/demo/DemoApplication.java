package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main Application Class
 * Content Creator Portfolio & Analytics Platform
 */
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.demo.infrastructure.persistence.repository")
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
