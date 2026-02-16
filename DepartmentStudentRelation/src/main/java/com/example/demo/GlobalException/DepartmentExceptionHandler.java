package com.example.demo.GlobalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.DepartmentSerException;

@ControllerAdvice
public class DepartmentExceptionHandler {

	@ExceptionHandler(exception = DepartmentSerException.class)
	public ResponseEntity<String> departmentExHandler(DepartmentSerException dsException) {
		return new ResponseEntity<String>(dsException.getMessage(), dsException.getHttpStatus());
	}

	@ExceptionHandler(exception = Exception.class)
	public ResponseEntity<String> handleException(Exception exception) {
		return new ResponseEntity<String>(exception.getMessage(), HttpStatus.BAD_REQUEST);
	}

}
