package com.example.demo.application.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for Creator entity
 */
public record CreatorDto(
	Long id,
	String username,
	String email,
	String displayName,
	String bio,
	String profileImageUrl,
	String websiteUrl,
	List<String> socialLinks,
	LocalDateTime createdAt,
	LocalDateTime updatedAt,
	boolean active
) {}


