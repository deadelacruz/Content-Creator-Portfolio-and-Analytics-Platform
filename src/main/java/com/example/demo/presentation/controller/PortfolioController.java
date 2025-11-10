package com.example.demo.presentation.controller;

import com.example.demo.application.dto.CreatePortfolioItemRequest;
import com.example.demo.application.dto.PortfolioItemDto;
import com.example.demo.application.usecase.CreatePortfolioItemUseCase;
import com.example.demo.domain.model.PortfolioItem;
import com.example.demo.domain.repository.PortfolioItemRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST Controller for Portfolio operations (Presentation Layer)
 */
@RestController
@RequestMapping("/api/public/portfolio")
@CrossOrigin(origins = "http://localhost:3000")
public class PortfolioController {
	private final CreatePortfolioItemUseCase createPortfolioItemUseCase;
	private final PortfolioItemRepository portfolioItemRepository;

	public PortfolioController(
		CreatePortfolioItemUseCase createPortfolioItemUseCase,
		PortfolioItemRepository portfolioItemRepository
	) {
		this.createPortfolioItemUseCase = createPortfolioItemUseCase;
		this.portfolioItemRepository = portfolioItemRepository;
	}

	@PostMapping
	public ResponseEntity<?> createPortfolioItem(@Valid @RequestBody CreatePortfolioItemRequest request) {
		try {
			PortfolioItemDto item = createPortfolioItemUseCase.execute(request);
			return ResponseEntity.status(HttpStatus.CREATED).body(item);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest()
				.body(Map.of("error", e.getMessage() != null ? e.getMessage() : "Invalid request"));
		}
	}

	@GetMapping("/creator/{creatorId}")
	public ResponseEntity<List<PortfolioItemDto>> getPortfolioByCreator(@PathVariable Long creatorId) {
		List<PortfolioItem> items = portfolioItemRepository.findByCreatorIdAndPublished(creatorId, true);
		List<PortfolioItemDto> dtos = items.stream()
			.map(this::toDto)
			.collect(Collectors.toList());
		return ResponseEntity.ok(dtos);
	}

	@GetMapping("/{id}")
	public ResponseEntity<PortfolioItemDto> getPortfolioItem(@PathVariable Long id) {
		return portfolioItemRepository.findById(id)
			.map(this::toDto)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	private PortfolioItemDto toDto(PortfolioItem item) {
		return new PortfolioItemDto(
			item.getId(),
			item.getCreatorId(),
			item.getTitle(),
			item.getDescription(),
			item.getContentType(),
			item.getContentUrl(),
			item.getThumbnailUrl(),
			item.getTags(),
			item.getViewCount(),
			item.getLikeCount(),
			item.getPublishedAt(),
			item.getCreatedAt(),
			item.getUpdatedAt(),
			item.isPublished()
		);
	}
}


