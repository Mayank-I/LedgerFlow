package com.ledgerflow.ledgerflow.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(VendorNotFoundException.class)
public ResponseEntity<Map<String,String>> handleException(VendorNotFoundException exception) {
	String message=exception.getMessage();
	Map<String,String> respone=Map.of("message",message);
	return new ResponseEntity<Map<String,String>>(respone, HttpStatus.NOT_FOUND);

}
}
