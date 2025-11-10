package com.example.demo.infrastructure.persistence.repository;

import com.example.demo.infrastructure.persistence.entity.CreatorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for CreatorEntity
 */
@Repository
public interface JpaCreatorRepository extends JpaRepository<CreatorEntity, Long> {
	Optional<CreatorEntity> findByUsername(String username);
	Optional<CreatorEntity> findByEmail(String email);
	boolean existsByUsername(String username);
	boolean existsByEmail(String email);
	List<CreatorEntity> findByActive(boolean active);
}


