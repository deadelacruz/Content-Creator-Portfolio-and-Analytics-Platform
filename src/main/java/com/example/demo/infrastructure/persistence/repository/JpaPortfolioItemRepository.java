package com.example.demo.infrastructure.persistence.repository;

import com.example.demo.infrastructure.persistence.entity.PortfolioItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * JPA Repository for PortfolioItemEntity
 */
@Repository
public interface JpaPortfolioItemRepository extends JpaRepository<PortfolioItemEntity, Long> {
	List<PortfolioItemEntity> findByCreatorId(Long creatorId);
	List<PortfolioItemEntity> findByCreatorIdAndPublished(Long creatorId, boolean published);
	List<PortfolioItemEntity> findByContentType(String contentType);
	List<PortfolioItemEntity> findByTagsContaining(String tag);
	long countByCreatorId(Long creatorId);
}


