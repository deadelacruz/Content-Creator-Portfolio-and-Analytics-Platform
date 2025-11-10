package com.example.demo.application.usecase;

import com.example.demo.application.dto.CreatorDto;
import com.example.demo.domain.model.Creator;
import com.example.demo.domain.repository.CreatorRepository;
import com.example.demo.infrastructure.config.mapper.CreatorMapper;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Use case for retrieving a creator
 * Uses MapStruct for DTO conversion
 */
@Service
public class GetCreatorUseCase {
	private final CreatorRepository creatorRepository;
	private final CreatorMapper mapper;

	public GetCreatorUseCase(CreatorRepository creatorRepository, CreatorMapper mapper) {
		this.creatorRepository = creatorRepository;
		this.mapper = mapper;
	}

	public Optional<CreatorDto> execute(Long id) {
		return creatorRepository.findById(id)
			.map(mapper::toDto);
	}

	public Optional<CreatorDto> executeByUsername(String username) {
		return creatorRepository.findByUsername(username)
			.map(mapper::toDto);
	}
}


