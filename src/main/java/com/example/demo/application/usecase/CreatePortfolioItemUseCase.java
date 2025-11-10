package com.example.demo.application.usecase;

import com.example.demo.application.dto.CreatePortfolioItemRequest;
import com.example.demo.application.dto.PortfolioItemDto;
import com.example.demo.domain.model.PortfolioItem;
import com.example.demo.domain.repository.CreatorRepository;
import com.example.demo.domain.repository.PortfolioItemRepository;
import org.springframework.stereotype.Service;

/**
 * Use case for creating a portfolio item
 */
@Service
public class CreatePortfolioItemUseCase {
	private final PortfolioItemRepository portfolioItemRepository;
	private final CreatorRepository creatorRepository;

	public CreatePortfolioItemUseCase(
		PortfolioItemRepository portfolioItemRepository,
		CreatorRepository creatorRepository
	) {
		this.portfolioItemRepository = portfolioItemRepository;
		this.creatorRepository = creatorRepository;
	}

	public PortfolioItemDto execute(CreatePortfolioItemRequest request) {
		// Validate creator exists
		if (creatorRepository.findById(request.creatorId()).isEmpty()) {
			throw new IllegalArgumentException("Creator not found");
		}

		// Create domain entity
		PortfolioItem item = new PortfolioItem(
			request.creatorId(),
			request.title(),
			request.contentType()
		);
		
		item.setDescription(request.description());
		item.setContentUrl(request.contentUrl());
		item.setThumbnailUrl(request.thumbnailUrl());
		
		if (request.tags() != null) {
			request.tags().forEach(item::addTag);
		}

		// Save through repository
		PortfolioItem savedItem = portfolioItemRepository.save(item);
		
		// Convert to DTO
		return toDto(savedItem);
	}

	private PortfolioItemDto toDto(PortfolioItem item) {
		return new PortfolioItemDto(
			item.getId(),
			item.getCreatorId(),
			item.getTitle(),
			item.getDescription(),
			item.getContentType(),
			item.getContentUrl(),
			item.getThumbnailUrl(),
			item.getTags(),
			item.getViewCount(),
			item.getLikeCount(),
			item.getPublishedAt(),
			item.getCreatedAt(),
			item.getUpdatedAt(),
			item.isPublished()
		);
	}
}


