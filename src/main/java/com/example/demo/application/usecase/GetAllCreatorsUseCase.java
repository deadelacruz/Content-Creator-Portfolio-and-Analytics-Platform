package com.example.demo.application.usecase;

import com.example.demo.application.dto.CreatorDto;
import com.example.demo.domain.model.Creator;
import com.example.demo.domain.repository.CreatorRepository;
import com.example.demo.infrastructure.config.mapper.CreatorMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Use case for retrieving all creators
 * Uses MapStruct for DTO conversion
 */
@Service
public class GetAllCreatorsUseCase {
	private final CreatorRepository creatorRepository;
	private final CreatorMapper mapper;

	public GetAllCreatorsUseCase(CreatorRepository creatorRepository, CreatorMapper mapper) {
		this.creatorRepository = creatorRepository;
		this.mapper = mapper;
	}

	public List<CreatorDto> execute() {
		return creatorRepository.findAll().stream()
			.map(mapper::toDto)
			.collect(Collectors.toList());
	}

	public List<CreatorDto> executeActive() {
		return creatorRepository.findByActive(true).stream()
			.map(mapper::toDto)
			.collect(Collectors.toList());
	}
}


