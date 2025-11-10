package com.example.demo.domain.exception;

import java.io.Serial;

/**
 * Base exception for domain-related errors
 * All domain exceptions should extend this class
 */
public class DomainException extends RuntimeException {
	
	@Serial
	private static final long serialVersionUID = 1L;
	
	public DomainException(String message) {
		super(message);
	}
	
	public DomainException(String message, Throwable cause) {
		super(message, cause);
	}
}

