package com.example.cashbook.controller.common.excpetion;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.cashbook.dto.exception.CustomException;
import com.example.cashbook.dto.exception.ErrorDefinition;
import com.example.cashbook.dto.exception.ErrorResponse;


/**
 * 
 * 
 * [Service]
	   ↓ throw
	CustomException
	   ↓
	ErrorDefinition (내부 기준)
	   ↓
	ErrorResponse (외부 응답)
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustom(CustomException e) {

        ErrorDefinition error = e.getError();

        return ResponseEntity
                .status(error.getStatus())
                .body(new ErrorResponse(
                        error.getCode(),
                        error.getMessage()
                ));
    }
}
