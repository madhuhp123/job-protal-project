package com.project.companymodule.exceptionhandler;

public class IdNotFoundException extends RuntimeException {
	public IdNotFoundException(String message)  {
		super(message);
	}
}
