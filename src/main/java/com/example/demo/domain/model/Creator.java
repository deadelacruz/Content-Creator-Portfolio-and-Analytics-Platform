package com.example.demo.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Domain Entity: Creator
 * Represents a content creator in the system
 */
public class Creator {
	private Long id;
	private String username;
	private String email;
	private String displayName;
	private String bio;
	private String profileImageUrl;
	private String websiteUrl;
	private List<String> socialLinks;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private boolean active;

	public Creator() {
		this.socialLinks = new ArrayList<>();
		this.active = true;
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}

	public Creator(String username, String email, String displayName) {
		this();
		this.username = username;
		this.email = email;
		this.displayName = displayName;
	}

	// Business logic methods
	public void updateProfile(String displayName, String bio, String websiteUrl) {
		if (displayName != null && !displayName.isBlank()) {
			this.displayName = displayName;
		}
		if (bio != null) {
			this.bio = bio;
		}
		if (websiteUrl != null) {
			this.websiteUrl = websiteUrl;
		}
		this.updatedAt = LocalDateTime.now();
	}

	public void addSocialLink(String link) {
		if (link != null && !link.isBlank() && !this.socialLinks.contains(link)) {
			this.socialLinks.add(link);
			this.updatedAt = LocalDateTime.now();
		}
	}

	public void removeSocialLink(String link) {
		this.socialLinks.remove(link);
		this.updatedAt = LocalDateTime.now();
	}

	public void deactivate() {
		this.active = false;
		this.updatedAt = LocalDateTime.now();
	}

	public void activate() {
		this.active = true;
		this.updatedAt = LocalDateTime.now();
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public String getProfileImageUrl() {
		return profileImageUrl;
	}

	public void setProfileImageUrl(String profileImageUrl) {
		this.profileImageUrl = profileImageUrl;
	}

	public String getWebsiteUrl() {
		return websiteUrl;
	}

	public void setWebsiteUrl(String websiteUrl) {
		this.websiteUrl = websiteUrl;
	}

	public List<String> getSocialLinks() {
		return new ArrayList<>(socialLinks);
	}

	public void setSocialLinks(List<String> socialLinks) {
		this.socialLinks = socialLinks != null ? new ArrayList<>(socialLinks) : new ArrayList<>();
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

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Creator creator = (Creator) o;
		return Objects.equals(id, creator.id) && Objects.equals(username, creator.username);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, username);
	}
}


