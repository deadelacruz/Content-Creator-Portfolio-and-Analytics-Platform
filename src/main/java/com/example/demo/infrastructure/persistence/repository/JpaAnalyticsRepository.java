package com.example.demo.infrastructure.persistence.repository;

import com.example.demo.infrastructure.persistence.entity.AnalyticsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for AnalyticsEntity
 */
@Repository
public interface JpaAnalyticsRepository extends JpaRepository<AnalyticsEntity, Long> {
	Optional<AnalyticsEntity> findByCreatorIdAndDate(Long creatorId, LocalDate date);
	List<AnalyticsEntity> findByCreatorId(Long creatorId);
	List<AnalyticsEntity> findByCreatorIdAndDateBetween(Long creatorId, LocalDate startDate, LocalDate endDate);
}


