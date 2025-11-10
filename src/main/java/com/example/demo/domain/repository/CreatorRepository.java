package com.example.demo.domain.repository;

import com.example.demo.domain.model.Creator;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Creator entity (Domain Layer)
 * Defines the contract for data access operations
 */
public interface CreatorRepository {
	Optional<Creator> findById(Long id);
	Optional<Creator> findByUsername(String username);
	Optional<Creator> findByEmail(String email);
	List<Creator> findAll();
	List<Creator> findByActive(boolean active);
	Creator save(Creator creator);
	void deleteById(Long id);
	boolean existsByUsername(String username);
	boolean existsByEmail(String email);
}


