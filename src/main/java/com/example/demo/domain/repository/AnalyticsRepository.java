package com.example.demo.domain.repository;

import com.example.demo.domain.model.Analytics;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Analytics entity (Domain Layer)
 */
public interface AnalyticsRepository {
	Optional<Analytics> findById(Long id);
	Optional<Analytics> findByCreatorIdAndDate(Long creatorId, LocalDate date);
	List<Analytics> findByCreatorId(Long creatorId);
	List<Analytics> findByCreatorIdAndDateBetween(Long creatorId, LocalDate startDate, LocalDate endDate);
	Analytics save(Analytics analytics);
	void deleteById(Long id);
}


