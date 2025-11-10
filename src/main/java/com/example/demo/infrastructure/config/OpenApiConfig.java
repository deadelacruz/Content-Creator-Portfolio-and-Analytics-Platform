package com.example.demo.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI/Swagger configuration for API documentation
 * Access documentation at: http://localhost:8080/swagger-ui.html
 * API JSON at: http://localhost:8080/v3/api-docs
 */
@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
			.info(new Info()
				.title("Content Creator Portfolio & Analytics Platform API")
				.version("1.0.0")
				.description("""
					RESTful API for managing content creators, portfolios, and analytics.
					
					## Architecture
					This API follows Clean Architecture principles with clear separation of concerns.
					
					## Features
					- Creator management (CRUD operations)
					- Portfolio item management
					- Analytics tracking and reporting
					- RESTful design with proper HTTP status codes
					
					## Authentication
					Currently, all endpoints are public. Authentication will be added in future versions.
					""")
				.contact(new Contact()
					.name("API Support")
					.email("support@example.com"))
				.license(new License()
					.name("MIT License")
					.url("https://opensource.org/licenses/MIT")))
			.servers(List.of(
				new Server()
					.url("http://localhost:8080")
					.description("Development server"),
				new Server()
					.url("https://api.example.com")
					.description("Production server")
			));
	}
}

