package com.example.demo.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Domain Entity: PortfolioItem
 * Represents a piece of content in a creator's portfolio
 */
public class PortfolioItem {
	private Long id;
	private Long creatorId;
	private String title;
	private String description;
	private String contentType; // VIDEO, IMAGE, ARTICLE, PODCAST, etc.
	private String contentUrl;
	private String thumbnailUrl;
	private List<String> tags;
	private int viewCount;
	private int likeCount;
	private LocalDateTime publishedAt;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private boolean published;

	public PortfolioItem() {
		this.tags = new ArrayList<>();
		this.viewCount = 0;
		this.likeCount = 0;
		this.published = false;
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}

	public PortfolioItem(Long creatorId, String title, String contentType) {
		this();
		this.creatorId = creatorId;
		this.title = title;
		this.contentType = contentType;
	}

	// Business logic methods
	public void publish() {
		if (this.title == null || this.title.isBlank()) {
			throw new IllegalStateException("Cannot publish item without a title");
		}
		if (this.contentUrl == null || this.contentUrl.isBlank()) {
			throw new IllegalStateException("Cannot publish item without content URL");
		}
		this.published = true;
		this.publishedAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}

	public void unpublish() {
		this.published = false;
		this.updatedAt = LocalDateTime.now();
	}

	public void incrementViewCount() {
		this.viewCount++;
		this.updatedAt = LocalDateTime.now();
	}

	public void incrementLikeCount() {
		this.likeCount++;
		this.updatedAt = LocalDateTime.now();
	}

	public void decrementLikeCount() {
		if (this.likeCount > 0) {
			this.likeCount--;
			this.updatedAt = LocalDateTime.now();
		}
	}

	public void addTag(String tag) {
		if (tag != null && !tag.isBlank() && !this.tags.contains(tag.toLowerCase())) {
			this.tags.add(tag.toLowerCase());
			this.updatedAt = LocalDateTime.now();
		}
	}

	public void removeTag(String tag) {
		this.tags.remove(tag.toLowerCase());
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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
		this.updatedAt = LocalDateTime.now();
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
		this.updatedAt = LocalDateTime.now();
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
		this.updatedAt = LocalDateTime.now();
	}

	public String getContentUrl() {
		return contentUrl;
	}

	public void setContentUrl(String contentUrl) {
		this.contentUrl = contentUrl;
		this.updatedAt = LocalDateTime.now();
	}

	public String getThumbnailUrl() {
		return thumbnailUrl;
	}

	public void setThumbnailUrl(String thumbnailUrl) {
		this.thumbnailUrl = thumbnailUrl;
		this.updatedAt = LocalDateTime.now();
	}

	public List<String> getTags() {
		return new ArrayList<>(tags);
	}

	public void setTags(List<String> tags) {
		this.tags = tags != null ? new ArrayList<>(tags) : new ArrayList<>();
	}

	public int getViewCount() {
		return viewCount;
	}

	public void setViewCount(int viewCount) {
		this.viewCount = viewCount;
	}

	public int getLikeCount() {
		return likeCount;
	}

	public void setLikeCount(int likeCount) {
		this.likeCount = likeCount;
	}

	public LocalDateTime getPublishedAt() {
		return publishedAt;
	}

	public void setPublishedAt(LocalDateTime publishedAt) {
		this.publishedAt = publishedAt;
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

	public boolean isPublished() {
		return published;
	}

	public void setPublished(boolean published) {
		this.published = published;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		PortfolioItem that = (PortfolioItem) o;
		return Objects.equals(id, that.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
}


