package com.example.demo.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;
import java.util.List;

/**
 * Request DTO for creating a portfolio item
 */
public record CreatePortfolioItemRequest(
	@NotNull(message = "Creator ID is required")
	Long creatorId,
	
	@NotBlank(message = "Title is required")
	@Size(max = 200, message = "Title must not exceed 200 characters")
	String title,
	
	@Size(max = 1000, message = "Description must not exceed 1000 characters")
	String description,
	
	@NotBlank(message = "Content type is required")
	String contentType,
	
	@NotBlank(message = "Content URL is required")
	@URL(message = "Content URL must be a valid URL")
	String contentUrl,
	
	@URL(message = "Thumbnail URL must be a valid URL")
	String thumbnailUrl,
	
	@Size(max = 10, message = "Maximum 10 tags allowed")
	List<@Size(max = 50, message = "Each tag must not exceed 50 characters") String> tags
) {}


