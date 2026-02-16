package com.example.demo.GlobalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.StudentSerException;

@ControllerAdvice
public class StudentExceptionHandler {

	@ExceptionHandler(exception = StudentSerException.class)
	public ResponseEntity<String> studentExceptionHandler(StudentSerException serException) {
		return new ResponseEntity<String>(serException.getMessage(), serException.getHttpStatus());
	}

	@ExceptionHandler(exception = Exception.class)
	public ResponseEntity<String> exceptionHandler(Exception exception)
	{
		return new ResponseEntity<String>(exception.getMessage(), HttpStatus.BAD_REQUEST);
	}
}
