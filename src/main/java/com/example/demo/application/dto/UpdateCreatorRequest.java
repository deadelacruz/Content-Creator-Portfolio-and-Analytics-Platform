package com.example.demo.application.dto;

/**
 * Request DTO for updating creator profile
 */
public record UpdateCreatorRequest(
	String displayName,
	String bio,
	String profileImageUrl,
	String websiteUrl
) {}


