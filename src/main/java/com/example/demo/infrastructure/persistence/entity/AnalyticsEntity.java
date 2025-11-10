package com.example.demo.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * JPA Entity for Analytics (Infrastructure Layer)
 */
@Entity
@Table(name = "analytics", uniqueConstraints = {
	@UniqueConstraint(columnNames = {"creator_id", "date"})
})
public class AnalyticsEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "creator_id", nullable = false)
	private Long creatorId;

	@Column(nullable = false)
	private LocalDate date;

	@Column(name = "total_views")
	private int totalViews = 0;

	@Column(name = "total_likes")
	private int totalLikes = 0;

	@Column(name = "total_followers")
	private int totalFollowers = 0;

	@Column(name = "new_followers")
	private int newFollowers = 0;

	@ElementCollection
	@CollectionTable(name = "analytics_views_by_content_type", joinColumns = @JoinColumn(name = "analytics_id"))
	@MapKeyColumn(name = "content_type")
	@Column(name = "view_count")
	private Map<String, Integer> viewsByContentType = new HashMap<>();

	@ElementCollection
	@CollectionTable(name = "analytics_views_by_platform", joinColumns = @JoinColumn(name = "analytics_id"))
	@MapKeyColumn(name = "platform")
	@Column(name = "view_count")
	private Map<String, Integer> viewsByPlatform = new HashMap<>();

	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = false)
	private LocalDateTime updatedAt;

	// Constructors
	public AnalyticsEntity() {}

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
		return viewsByContentType;
	}

	public void setViewsByContentType(Map<String, Integer> viewsByContentType) {
		this.viewsByContentType = viewsByContentType != null ? new HashMap<>(viewsByContentType) : new HashMap<>();
	}

	public Map<String, Integer> getViewsByPlatform() {
		return viewsByPlatform;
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
}


