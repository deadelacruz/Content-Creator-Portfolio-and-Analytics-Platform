package com.example.demo.domain.exception;

import java.io.Serial;

/**
 * Exception thrown when attempting to create a creator with an email that already exists
 */
public class DuplicateEmailException extends DomainException {
	
	@Serial
	private static final long serialVersionUID = 1L;
	
	public DuplicateEmailException(String email) {
		super(String.format("Email '%s' already exists", email));
	}
}

