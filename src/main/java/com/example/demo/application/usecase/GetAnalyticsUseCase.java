package com.example.demo.application.usecase;

import com.example.demo.application.dto.AnalyticsDto;
import com.example.demo.domain.model.Analytics;
import com.example.demo.domain.repository.AnalyticsRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Use case for retrieving analytics data
 */
@Service
public class GetAnalyticsUseCase {
	private final AnalyticsRepository analyticsRepository;

	public GetAnalyticsUseCase(AnalyticsRepository analyticsRepository) {
		this.analyticsRepository = analyticsRepository;
	}

	public List<AnalyticsDto> execute(Long creatorId, LocalDate startDate, LocalDate endDate) {
		List<Analytics> analytics = analyticsRepository.findByCreatorIdAndDateBetween(
			creatorId, startDate, endDate
		);
		
		return analytics.stream()
			.map(this::toDto)
			.collect(Collectors.toList());
	}

	public Optional<AnalyticsDto> executeForDate(Long creatorId, LocalDate date) {
		return analyticsRepository.findByCreatorIdAndDate(creatorId, date)
			.map(this::toDto);
	}

	private AnalyticsDto toDto(Analytics analytics) {
		return new AnalyticsDto(
			analytics.getId(),
			analytics.getCreatorId(),
			analytics.getDate(),
			analytics.getTotalViews(),
			analytics.getTotalLikes(),
			analytics.getTotalFollowers(),
			analytics.getNewFollowers(),
			analytics.getViewsByContentType(),
			analytics.getViewsByPlatform(),
			analytics.getCreatedAt(),
			analytics.getUpdatedAt()
		);
	}
}

