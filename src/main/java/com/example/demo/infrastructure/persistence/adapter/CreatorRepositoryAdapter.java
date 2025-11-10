package com.example.demo.infrastructure.persistence.adapter;

import com.example.demo.domain.model.Creator;
import com.example.demo.domain.repository.CreatorRepository;
import com.example.demo.infrastructure.config.mapper.CreatorMapper;
import com.example.demo.infrastructure.persistence.entity.CreatorEntity;
import com.example.demo.infrastructure.persistence.repository.JpaCreatorRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementing CreatorRepository (Infrastructure Layer)
 * Bridges domain and infrastructure layers
 * Uses MapStruct for entity mapping to reduce boilerplate
 */
@Component
public class CreatorRepositoryAdapter implements CreatorRepository {
	private final JpaCreatorRepository jpaRepository;
	private final CreatorMapper mapper;

	public CreatorRepositoryAdapter(JpaCreatorRepository jpaRepository, CreatorMapper mapper) {
		this.jpaRepository = jpaRepository;
		this.mapper = mapper;
	}

	@Override
	public Optional<Creator> findById(Long id) {
		return jpaRepository.findById(id).map(this::toDomain);
	}

	@Override
	public Optional<Creator> findByUsername(String username) {
		return jpaRepository.findByUsername(username).map(this::toDomain);
	}

	@Override
	public Optional<Creator> findByEmail(String email) {
		return jpaRepository.findByEmail(email).map(this::toDomain);
	}

	@Override
	public List<Creator> findAll() {
		return jpaRepository.findAll().stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public List<Creator> findByActive(boolean active) {
		return jpaRepository.findByActive(active).stream()
			.map(this::toDomain)
			.collect(Collectors.toList());
	}

	@Override
	public Creator save(Creator creator) {
		CreatorEntity entity = toEntity(creator);
		CreatorEntity saved = jpaRepository.save(entity);
		return toDomain(saved);
	}

	@Override
	public void deleteById(Long id) {
		jpaRepository.deleteById(id);
	}

	@Override
	public boolean existsByUsername(String username) {
		return jpaRepository.existsByUsername(username);
	}

	@Override
	public boolean existsByEmail(String email) {
		return jpaRepository.existsByEmail(email);
	}

	private Creator toDomain(CreatorEntity entity) {
		return mapper.toDomain(entity);
	}

	private CreatorEntity toEntity(Creator creator) {
		return mapper.toEntity(creator);
	}
}


