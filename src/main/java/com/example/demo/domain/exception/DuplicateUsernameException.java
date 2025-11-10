package com.example.demo.domain.exception;

import java.io.Serial;

/**
 * Exception thrown when attempting to create a creator with a username that already exists
 */
public class DuplicateUsernameException extends DomainException {
	
	@Serial
	private static final long serialVersionUID = 1L;
	
	public DuplicateUsernameException(String username) {
		super(String.format("Username '%s' already exists", username));
	}
}

