package com.example.demo.presentation.controller;

import com.example.demo.application.dto.CreateCreatorRequest;
import com.example.demo.application.dto.CreatorDto;
import com.example.demo.application.dto.UpdateCreatorRequest;
import com.example.demo.application.usecase.CreateCreatorUseCase;
import com.example.demo.application.usecase.GetAllCreatorsUseCase;
import com.example.demo.application.usecase.GetCreatorUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * REST Controller for Creator operations (Presentation Layer)
 */
@RestController
@RequestMapping("/api/public/creators")
@CrossOrigin(origins = "http://localhost:3000")
public class CreatorController {
	private final CreateCreatorUseCase createCreatorUseCase;
	private final GetCreatorUseCase getCreatorUseCase;
	private final GetAllCreatorsUseCase getAllCreatorsUseCase;

	public CreatorController(
		CreateCreatorUseCase createCreatorUseCase,
		GetCreatorUseCase getCreatorUseCase,
		GetAllCreatorsUseCase getAllCreatorsUseCase
	) {
		this.createCreatorUseCase = createCreatorUseCase;
		this.getCreatorUseCase = getCreatorUseCase;
		this.getAllCreatorsUseCase = getAllCreatorsUseCase;
	}

	@GetMapping
	public ResponseEntity<List<CreatorDto>> getAllCreators() {
		List<CreatorDto> creators = getAllCreatorsUseCase.executeActive();
		return ResponseEntity.ok(creators);
	}

	@PostMapping
	public ResponseEntity<?> createCreator(@Valid @RequestBody CreateCreatorRequest request) {
		try {
			CreatorDto creator = createCreatorUseCase.execute(request);
			return ResponseEntity.status(HttpStatus.CREATED).body(creator);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest()
				.body(Map.of("error", e.getMessage() != null ? e.getMessage() : "Invalid request"));
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<CreatorDto> getCreator(@PathVariable Long id) {
		Optional<CreatorDto> creator = getCreatorUseCase.execute(id);
		return creator.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/username/{username}")
	public ResponseEntity<CreatorDto> getCreatorByUsername(@PathVariable String username) {
		// Validate username format - reject placeholder-like values
		if (username == null || username.isBlank()) {
			throw new IllegalArgumentException("Username cannot be null or blank");
		}
		if (username.contains("{") || username.contains("}")) {
			throw new IllegalArgumentException("Invalid username format. Username cannot contain braces");
		}
		
		Optional<CreatorDto> creator = getCreatorUseCase.executeByUsername(username);
		return creator.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}
}

