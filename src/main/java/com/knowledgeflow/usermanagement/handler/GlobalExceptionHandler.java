package com.knowledgeflow.usermanagement.handler;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.knowledgeflow.usermanagement.exception.BusinessException;
import com.knowledgeflow.usermanagement.util.ApiResponse;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ApiResponse<Object>> handleBusiness(BusinessException ex) {
		log.error(ex.getMessage());
		return ResponseEntity.badRequest()
				.body(ApiResponse.builder().success(false).message(ex.getMessage()).timestamp(Instant.now()).build());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Object>> handleValidation(MethodArgumentNotValidException ex) {

		String error = ex.getBindingResult().getFieldError().getDefaultMessage();

		return ResponseEntity.badRequest()
				.body(ApiResponse.builder().success(false).message(error).timestamp(Instant.now()).build());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Object>> handleGeneral(Exception ex) {
		
		log.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
				ApiResponse.builder().success(false).message("Internal Server Error").timestamp(Instant.now()).build());
	}

}
