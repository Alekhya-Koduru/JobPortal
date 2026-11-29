package com.example.JobPortal.exception;

public class EmailAlreadyExistsException extends RuntimeException  {
	public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
