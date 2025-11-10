package com.example.demo.infrastructure.persistence.adapter;

import com.example.demo.domain.model.Analytics;
import com.example.demo.domain.repository.AnalyticsRepository;
import com.example.demo.infrastructure.config.mapper.AnalyticsMapper;
import com.example.demo.infrastructure.persistence.entity.AnalyticsEntity;
import com.example.demo.infrastructure.persistence.repository.JpaAnalyticsRepository;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementing AnalyticsRepository
 * Uses MapStruct for entity mapping
 */
@Component
public class AnalyticsRepositoryAdapter implements AnalyticsRepository {
	private final JpaAnalyticsRepository jpaRepository;
	private final AnalyticsMapper mapper;

	public AnalyticsRepositoryAdapter(JpaAnalyticsRepository jpaRepository, AnalyticsMapper mapper) {
		this.jpaRepository = jpaRepository;
		this.mapper = mapper;
	}

	@Override
	public Optional<Analytics> findById(Long id) {
		return jpaRepository.findById(id).map(this::toDomain);
	}

	@Override
	public Optional<Analytics> findByCreatorIdAndDate(Long creatorId, LocalDate date) {
		return jpaRepository.findByCreatorIdAndDate(creatorId, date).map(this::toDomain);
	}

	@Override
	public List<Analytics> findByCreatorId(Long creatorId) {
		return jpaRepository.findByCreatorId(creatorId).stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public List<Analytics> findByCreatorIdAndDateBetween(Long creatorId, LocalDate startDate, LocalDate endDate) {
		return jpaRepository.findByCreatorIdAndDateBetween(creatorId, startDate, endDate).stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public Analytics save(Analytics analytics) {
		AnalyticsEntity entity = toEntity(analytics);
		AnalyticsEntity saved = jpaRepository.save(entity);
		return toDomain(saved);
	}

	@Override
	public void deleteById(Long id) {
		jpaRepository.deleteById(id);
	}

	private Analytics toDomain(AnalyticsEntity entity) {
		return mapper.toDomain(entity);
	}

	private AnalyticsEntity toEntity(Analytics analytics) {
		return mapper.toEntity(analytics);
	}
}


