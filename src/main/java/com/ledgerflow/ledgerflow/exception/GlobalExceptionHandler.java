package com.ledgerflow.ledgerflow.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(VendorNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleException(VendorNotFoundException exception) {
		String message = exception.getMessage();
		Map<String, String> respone = Map.of("message", message);
		return new ResponseEntity<Map<String, String>>(respone, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidException(MethodArgumentNotValidException exception) {
		BindingResult results = exception.getBindingResult();
		Map<String, String> map = new HashMap<String, String>();
		for (FieldError result : results.getFieldErrors()) {
			String name = result.getField();
			String message = result.getDefaultMessage();
			map.put(name, message);

		}
		return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException exception) {

		Map<String, String> response = Map.of("message", exception.getMessage());

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
}
