package com.knowledgeflow.usermanagement.util;

import java.time.Instant;

import lombok.Builder;

@Builder
public record ApiResponse <T>(
	boolean success,
	String message,
	int statusCode,
	T data,
	Instant timestamp,
	String traceId
	){}

