package com.example.demo.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Domain Entity: Analytics
 * Represents analytics data for a creator
 */
public class Analytics {
	private Long id;
	private Long creatorId;
	private LocalDate date;
	private int totalViews;
	private int totalLikes;
	private int totalFollowers;
	private int newFollowers;
	private Map<String, Integer> viewsByContentType;
	private Map<String, Integer> viewsByPlatform;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	public Analytics() {
		this.viewsByContentType = new HashMap<>();
		this.viewsByPlatform = new HashMap<>();
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}

	public Analytics(Long creatorId, LocalDate date) {
		this();
		this.creatorId = creatorId;
		this.date = date;
	}

	// Business logic methods
	public void recordView(String contentType, String platform) {
		this.totalViews++;
		if (contentType != null) {
			this.viewsByContentType.merge(contentType, 1, Integer::sum);
		}
		if (platform != null) {
			this.viewsByPlatform.merge(platform, 1, Integer::sum);
		}
		this.updatedAt = LocalDateTime.now();
	}

	public void recordLike() {
		this.totalLikes++;
		this.updatedAt = LocalDateTime.now();
	}

	public void recordNewFollower() {
		this.totalFollowers++;
		this.newFollowers++;
		this.updatedAt = LocalDateTime.now();
	}

	public void updateFollowerCount(int count) {
		this.totalFollowers = count;
		this.updatedAt = LocalDateTime.now();
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getCreatorId() {
		return creatorId;
	}

	public void setCreatorId(Long creatorId) {
		this.creatorId = creatorId;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public int getTotalViews() {
		return totalViews;
	}

	public void setTotalViews(int totalViews) {
		this.totalViews = totalViews;
	}

	public int getTotalLikes() {
		return totalLikes;
	}

	public void setTotalLikes(int totalLikes) {
		this.totalLikes = totalLikes;
	}

	public int getTotalFollowers() {
		return totalFollowers;
	}

	public void setTotalFollowers(int totalFollowers) {
		this.totalFollowers = totalFollowers;
	}

	public int getNewFollowers() {
		return newFollowers;
	}

	public void setNewFollowers(int newFollowers) {
		this.newFollowers = newFollowers;
	}

	public Map<String, Integer> getViewsByContentType() {
		return new HashMap<>(viewsByContentType);
	}

	public void setViewsByContentType(Map<String, Integer> viewsByContentType) {
		this.viewsByContentType = viewsByContentType != null ? new HashMap<>(viewsByContentType) : new HashMap<>();
	}

	public Map<String, Integer> getViewsByPlatform() {
		return new HashMap<>(viewsByPlatform);
	}

	public void setViewsByPlatform(Map<String, Integer> viewsByPlatform) {
		this.viewsByPlatform = viewsByPlatform != null ? new HashMap<>(viewsByPlatform) : new HashMap<>();
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Analytics analytics = (Analytics) o;
		return Objects.equals(id, analytics.id) && Objects.equals(creatorId, analytics.creatorId) && Objects.equals(date, analytics.date);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, creatorId, date);
	}
}


