package com.example.cashbook.dto.exception;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorDefinition {
	
	private final String code;
    private final HttpStatus status;
    private final String message;
}
