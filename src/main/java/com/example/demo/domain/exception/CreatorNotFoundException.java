package com.example.demo.domain.exception;

import java.io.Serial;

/**
 * Exception thrown when a creator is not found
 */
public class CreatorNotFoundException extends DomainException {
	
	@Serial
	private static final long serialVersionUID = 1L;
	
	public CreatorNotFoundException(Long id) {
		super(String.format("Creator with ID %d not found", id));
	}
	
	public CreatorNotFoundException(String username) {
		super(String.format("Creator with username '%s' not found", username));
	}
}

