package com.ashish.error;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorAdvicer {
	
	
	@ExceptionHandler(ErrorNotFound.class)
	public ResponseEntity<ErrorDetails> customException(ErrorNotFound e) {
		
		ErrorDetails errorDetails = new ErrorDetails(LocalDateTime.now(),e.getMessage(),"error 404 not found");
		
		return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
		    
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> customException1(Exception e) {
		
		ErrorDetails errorDetails = new ErrorDetails(LocalDateTime.now(),e.getMessage(),"server error come");
		
		return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
		    
	}
	
	

}
