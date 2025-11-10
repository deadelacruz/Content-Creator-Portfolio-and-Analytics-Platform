package com.example.demo.application.usecase;

import com.example.demo.application.dto.CreateCreatorRequest;
import com.example.demo.application.dto.CreatorDto;
import com.example.demo.domain.exception.DuplicateEmailException;
import com.example.demo.domain.exception.DuplicateUsernameException;
import com.example.demo.domain.model.Creator;
import com.example.demo.domain.repository.CreatorRepository;
import com.example.demo.infrastructure.config.mapper.CreatorMapper;
import org.springframework.stereotype.Service;

/**
 * Use case for creating a new creator
 * Implements Single Responsibility Principle
 * Uses MapStruct for DTO conversion
 */
@Service
public class CreateCreatorUseCase {
	private final CreatorRepository creatorRepository;
	private final CreatorMapper mapper;

	public CreateCreatorUseCase(CreatorRepository creatorRepository, CreatorMapper mapper) {
		this.creatorRepository = creatorRepository;
		this.mapper = mapper;
	}

	public CreatorDto execute(CreateCreatorRequest request) {
		// Validate business rules
		if (creatorRepository.existsByUsername(request.username())) {
			throw new DuplicateUsernameException(request.username());
		}
		if (creatorRepository.existsByEmail(request.email())) {
			throw new DuplicateEmailException(request.email());
		}

		// Create domain entity
		Creator creator = new Creator(request.username(), request.email(), request.displayName());
		
		// Save through repository
		Creator savedCreator = creatorRepository.save(creator);
		
		// Convert to DTO using MapStruct
		return mapper.toDto(savedCreator);
	}
}


