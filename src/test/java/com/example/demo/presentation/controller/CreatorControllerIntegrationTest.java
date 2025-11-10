package com.example.demo.presentation.controller;

import com.example.demo.application.dto.CreateCreatorRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for CreatorController
 * Tests the full stack from HTTP request to database
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class CreatorControllerIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void shouldCreateCreatorSuccessfully() throws Exception {
		CreateCreatorRequest request = new CreateCreatorRequest(
			"testuser",
			"test@example.com",
			"Test User",
			"password123"
		);

		mockMvc.perform(post("/api/public/creators")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(request)))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.username").value("testuser"))
			.andExpect(jsonPath("$.email").value("test@example.com"))
			.andExpect(jsonPath("$.displayName").value("Test User"));
	}

	@Test
	void shouldReturnConflictWhenUsernameExists() throws Exception {
		// Create first creator
		CreateCreatorRequest firstRequest = new CreateCreatorRequest(
			"duplicateuser",
			"first@example.com",
			"First User",
			"password123"
		);

		mockMvc.perform(post("/api/public/creators")
			.contentType(MediaType.APPLICATION_JSON)
			.content(objectMapper.writeValueAsString(firstRequest)))
			.andExpect(status().isCreated());

		// Try to create second creator with same username
		CreateCreatorRequest secondRequest = new CreateCreatorRequest(
			"duplicateuser",
			"second@example.com",
			"Second User",
			"password123"
		);

		mockMvc.perform(post("/api/public/creators")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(secondRequest)))
			.andExpect(status().isConflict())
			.andExpect(jsonPath("$.message").value("Username 'duplicateuser' already exists"));
	}

	@Test
	void shouldGetAllCreators() throws Exception {
		mockMvc.perform(get("/api/public/creators"))
			.andExpect(status().isOk())
			.andExpect(content().contentType(MediaType.APPLICATION_JSON));
	}

	@Test
	void shouldReturnNotFoundForNonExistentCreator() throws Exception {
		mockMvc.perform(get("/api/public/creators/99999"))
			.andExpect(status().isNotFound());
	}
}

