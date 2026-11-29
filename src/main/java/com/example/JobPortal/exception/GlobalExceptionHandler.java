package com.example.JobPortal.exception;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	  @ExceptionHandler(MethodArgumentNotValidException.class)
	  @ResponseStatus(HttpStatus.BAD_REQUEST)
	    public Map<String, String> handleValidationErrors(MethodArgumentNotValidException ex) {

	        Map<String, String> errors = new HashMap<>();

	        ex.getBindingResult().getFieldErrors().forEach(error -> {
	            errors.put(error.getField(), error.getDefaultMessage());
	        });

	        return errors;
	    }
	  @ExceptionHandler(EmailAlreadyExistsException.class)
	  @ResponseStatus(HttpStatus.BAD_REQUEST)
	  public Map<String, String> handleEmailAlreadyExists(EmailAlreadyExistsException ex) {

	      Map<String, String> error = new HashMap<>();
	      error.put("email", ex.getMessage());

	      return error;
	  } 
	  @ExceptionHandler(DuplicateApplicationException.class)
	  @ResponseStatus(HttpStatus.BAD_REQUEST)
	  public Map<String, String> handleDuplicateApplication(
	          DuplicateApplicationException ex) {

	      Map<String, String> error = new HashMap<>();
	      error.put("application", ex.getMessage());

	      return error;
	  }
	    @ExceptionHandler(IllegalArgumentException.class)
	    @ResponseStatus(HttpStatus.BAD_REQUEST)
	    public Map<String, String> handleInvalidStatus(IllegalArgumentException ex) {

	        Map<String, String> error = new HashMap<>();
	        error.put("status", ex.getMessage());

	        return error;
	    }
}
