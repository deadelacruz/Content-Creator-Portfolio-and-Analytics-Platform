package com.example.demo.presentation.controller;

import com.example.demo.application.dto.AnalyticsDto;
import com.example.demo.application.usecase.GetAnalyticsUseCase;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller for Analytics operations (Presentation Layer)
 */
@RestController
@RequestMapping("/api/public/analytics")
@CrossOrigin(origins = "http://localhost:3000")
public class AnalyticsController {
	private final GetAnalyticsUseCase getAnalyticsUseCase;

	public AnalyticsController(GetAnalyticsUseCase getAnalyticsUseCase) {
		this.getAnalyticsUseCase = getAnalyticsUseCase;
	}

	@GetMapping("/creator/{creatorId}")
	public ResponseEntity<List<AnalyticsDto>> getAnalytics(
		@PathVariable Long creatorId,
		@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
		@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
	) {
		List<AnalyticsDto> analytics = getAnalyticsUseCase.execute(creatorId, startDate, endDate);
		return ResponseEntity.ok(analytics);
	}

	@GetMapping("/creator/{creatorId}/date/{date}")
	public ResponseEntity<AnalyticsDto> getAnalyticsForDate(
		@PathVariable Long creatorId,
		@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
	) {
		return getAnalyticsUseCase.executeForDate(creatorId, date)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}
}


