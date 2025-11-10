package com.example.demo.domain.repository;

import com.example.demo.domain.model.PortfolioItem;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for PortfolioItem entity (Domain Layer)
 */
public interface PortfolioItemRepository {
	Optional<PortfolioItem> findById(Long id);
	List<PortfolioItem> findByCreatorId(Long creatorId);
	List<PortfolioItem> findByCreatorIdAndPublished(Long creatorId, boolean published);
	List<PortfolioItem> findByContentType(String contentType);
	List<PortfolioItem> findByTagsContaining(String tag);
	PortfolioItem save(PortfolioItem item);
	void deleteById(Long id);
	long countByCreatorId(Long creatorId);
}


