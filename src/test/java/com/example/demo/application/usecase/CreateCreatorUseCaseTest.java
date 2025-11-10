package com.example.demo.application.usecase;

import com.example.demo.application.dto.CreateCreatorRequest;
import com.example.demo.application.dto.CreatorDto;
import com.example.demo.domain.exception.DuplicateEmailException;
import com.example.demo.domain.exception.DuplicateUsernameException;
import com.example.demo.domain.model.Creator;
import com.example.demo.domain.repository.CreatorRepository;
import com.example.demo.infrastructure.config.mapper.CreatorMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CreateCreatorUseCase
 */
@ExtendWith(MockitoExtension.class)
class CreateCreatorUseCaseTest {

	@Mock
	private CreatorRepository creatorRepository;

	@Mock
	private CreatorMapper mapper;

	@InjectMocks
	private CreateCreatorUseCase useCase;

	private CreateCreatorRequest validRequest;
	private Creator savedCreator;
	private CreatorDto expectedDto;

	@BeforeEach
	void setUp() {
		validRequest = new CreateCreatorRequest(
			"johndoe",
			"john@example.com",
			"John Doe",
			"password123"
		);

		savedCreator = new Creator("johndoe", "john@example.com", "John Doe");
		savedCreator.setId(1L);

		expectedDto = new CreatorDto(
			1L,
			"johndoe",
			"john@example.com",
			"John Doe",
			null,
			null,
			null,
			null,
			null,
			null,
			true
		);
	}

	@Test
	void shouldCreateCreatorSuccessfully() {
		// Given
		when(creatorRepository.existsByUsername("johndoe")).thenReturn(false);
		when(creatorRepository.existsByEmail("john@example.com")).thenReturn(false);
		when(creatorRepository.save(any(Creator.class))).thenReturn(savedCreator);
		when(mapper.toDto(savedCreator)).thenReturn(expectedDto);

		// When
		CreatorDto result = useCase.execute(validRequest);

		// Then
		assertNotNull(result);
		assertEquals("johndoe", result.username());
		assertEquals("john@example.com", result.email());
		assertEquals("John Doe", result.displayName());
		
		verify(creatorRepository).existsByUsername("johndoe");
		verify(creatorRepository).existsByEmail("john@example.com");
		verify(creatorRepository).save(any(Creator.class));
		verify(mapper).toDto(savedCreator);
	}

	@Test
	void shouldThrowExceptionWhenUsernameExists() {
		// Given
		when(creatorRepository.existsByUsername("johndoe")).thenReturn(true);

		// When & Then
		assertThrows(DuplicateUsernameException.class, () -> useCase.execute(validRequest));
		
		verify(creatorRepository).existsByUsername("johndoe");
		verify(creatorRepository, never()).existsByEmail(anyString());
		verify(creatorRepository, never()).save(any(Creator.class));
	}

	@Test
	void shouldThrowExceptionWhenEmailExists() {
		// Given
		when(creatorRepository.existsByUsername("johndoe")).thenReturn(false);
		when(creatorRepository.existsByEmail("john@example.com")).thenReturn(true);

		// When & Then
		assertThrows(DuplicateEmailException.class, () -> useCase.execute(validRequest));
		
		verify(creatorRepository).existsByUsername("johndoe");
		verify(creatorRepository).existsByEmail("john@example.com");
		verify(creatorRepository, never()).save(any(Creator.class));
	}
}

