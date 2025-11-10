package com.example.demo.application.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for PortfolioItem entity
 */
public record PortfolioItemDto(
	Long id,
	Long creatorId,
	String title,
	String description,
	String contentType,
	String contentUrl,
	String thumbnailUrl,
	List<String> tags,
	int viewCount,
	int likeCount,
	LocalDateTime publishedAt,
	LocalDateTime createdAt,
	LocalDateTime updatedAt,
	boolean published
) {}


