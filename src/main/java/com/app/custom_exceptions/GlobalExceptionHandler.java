package com.app.custom_exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	 @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
	        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
	    }
	 
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
	        Map<String, String> fieldErrors = new HashMap<>();
	        ex.getBindingResult().getFieldErrors()
	                .forEach(err -> fieldErrors.put(err.getField(), err.getDefaultMessage()));

	        Map<String, Object> body = new HashMap<>();
	        body.put("timestamp", LocalDateTime.now());
	        body.put("status", HttpStatus.BAD_REQUEST.value());
	        body.put("error", "Validation Failed");
	        body.put("details", fieldErrors);
	        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	    }
	 
	 @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
	    public ResponseEntity<Map<String, Object>> handleBadInput(Exception ex) {
	        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Invalid request parameter or malformed JSON/Enum value.");
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
	        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
	    }

	    private ResponseEntity<Map<String, Object>> buildErrorResponse(HttpStatus status, String message) {
	        Map<String, Object> body = new HashMap<>();
	        body.put("timestamp", LocalDateTime.now());
	        body.put("status", status.value());
	        body.put("error", status.getReasonPhrase());
	        body.put("message", message);
	        return new ResponseEntity<>(body, status);
	    }

}
