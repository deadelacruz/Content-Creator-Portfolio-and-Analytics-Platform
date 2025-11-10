package com.example.demo.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Request DTO for creating a new creator
 */
public record CreateCreatorRequest(
	@NotBlank(message = "Username is required")
	@Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
	@Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Username can only contain letters, numbers, and underscores")
	String username,
	
	@NotBlank(message = "Email is required")
	@Email(message = "Email must be valid")
	@Size(max = 255, message = "Email must not exceed 255 characters")
	String email,
	
	@NotBlank(message = "Display name is required")
	@Size(min = 1, max = 100, message = "Display name must be between 1 and 100 characters")
	String displayName,
	
	@Size(max = 500, message = "Password must not exceed 500 characters")
	String password
) {}


