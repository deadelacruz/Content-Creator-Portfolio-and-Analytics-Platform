package com.example.demo.infrastructure.persistence.adapter;

import com.example.demo.domain.model.PortfolioItem;
import com.example.demo.domain.repository.PortfolioItemRepository;
import com.example.demo.infrastructure.config.mapper.PortfolioItemMapper;
import com.example.demo.infrastructure.persistence.entity.PortfolioItemEntity;
import com.example.demo.infrastructure.persistence.repository.JpaPortfolioItemRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementing PortfolioItemRepository
 * Uses MapStruct for entity mapping
 */
@Component
public class PortfolioItemRepositoryAdapter implements PortfolioItemRepository {
	private final JpaPortfolioItemRepository jpaRepository;
	private final PortfolioItemMapper mapper;

	public PortfolioItemRepositoryAdapter(JpaPortfolioItemRepository jpaRepository, PortfolioItemMapper mapper) {
		this.jpaRepository = jpaRepository;
		this.mapper = mapper;
	}

	@Override
	public Optional<PortfolioItem> findById(Long id) {
		return jpaRepository.findById(id).map(this::toDomain);
	}

	@Override
	public List<PortfolioItem> findByCreatorId(Long creatorId) {
		return jpaRepository.findByCreatorId(creatorId).stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public List<PortfolioItem> findByCreatorIdAndPublished(Long creatorId, boolean published) {
		return jpaRepository.findByCreatorIdAndPublished(creatorId, published).stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public List<PortfolioItem> findByContentType(String contentType) {
		return jpaRepository.findByContentType(contentType).stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public List<PortfolioItem> findByTagsContaining(String tag) {
		return jpaRepository.findByTagsContaining(tag).stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public PortfolioItem save(PortfolioItem item) {
		PortfolioItemEntity entity = toEntity(item);
		PortfolioItemEntity saved = jpaRepository.save(entity);
		return toDomain(saved);
	}

	@Override
	public void deleteById(Long id) {
		jpaRepository.deleteById(id);
	}

	@Override
	public long countByCreatorId(Long creatorId) {
		return jpaRepository.countByCreatorId(creatorId);
	}

	private PortfolioItem toDomain(PortfolioItemEntity entity) {
		return mapper.toDomain(entity);
	}

	private PortfolioItemEntity toEntity(PortfolioItem item) {
		return mapper.toEntity(item);
	}
}


