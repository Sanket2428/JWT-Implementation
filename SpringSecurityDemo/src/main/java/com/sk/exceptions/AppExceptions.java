package com.sk.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptions {
//	@ExceptionHandler(StudentSaveException.class)
//	public ResponseEntity<ErrorResponse> handleSaveStudent(StudentSaveException ex){
//		ErrorResponse error = new ErrorResponse(
//				ex.getMessage(),
//                HttpStatus.NOT_FOUND.value(),
//                LocalDateTime.now()
//				);
//		 return new ResponseEntity<ErrorResponse>(error, HttpStatus.NOT_FOUND);
//	}
	
	@ExceptionHandler(EntityNotFound.class)
	public ResponseEntity<ErrorResponse> handleEntityNotFound(EntityNotFound e){
		ErrorResponse error = new ErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST.value(), LocalDateTime.now());
		return new ResponseEntity<ErrorResponse>(error, HttpStatus.BAD_REQUEST);
	}
}
