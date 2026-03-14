package com.project.companymodule.exceptionhandler;

import java.time.LocalDateTime;

public class ErrorResponse {
	private String message;
	private int status;
	private LocalDateTime localDateTime;
	public String getMessage() {
		return message;
	}
	public ErrorResponse(String message, int status) {
		super();
		this.message = message;
		this.status = status;
		this.localDateTime = localDateTime.now();
	}
	public int getStatus() {
		return status;
	}
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
}
