package com.example.demo.presentation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Home Controller for root endpoint
 */
@RestController
public class HomeController {

	@GetMapping("/")
	public ResponseEntity<Map<String, Object>> home() {
		Map<String, Object> response = new HashMap<>();
		response.put("message", "Content Creator Portfolio & Analytics Platform API");
		response.put("version", "1.0.0");
		response.put("status", "running");
		response.put("endpoints", Map.of(
			"creators", "/api/public/creators",
			"portfolio", "/api/public/portfolio",
			"analytics", "/api/public/analytics",
			"h2-console", "/h2-console",
			"actuator", "/actuator/health"
		));
		return ResponseEntity.ok(response);
	}
}

