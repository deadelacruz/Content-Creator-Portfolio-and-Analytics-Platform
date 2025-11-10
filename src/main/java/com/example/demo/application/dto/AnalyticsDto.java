package com.example.demo.application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * DTO for Analytics entity
 */
public record AnalyticsDto(
	Long id,
	Long creatorId,
	LocalDate date,
	int totalViews,
	int totalLikes,
	int totalFollowers,
	int newFollowers,
	Map<String, Integer> viewsByContentType,
	Map<String, Integer> viewsByPlatform,
	LocalDateTime createdAt,
	LocalDateTime updatedAt
) {}


