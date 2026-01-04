package com.sandhya.TicketBookingAPI.Globalexception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sandhya.TicketBookingAPI.exception.PassengerNotFoundException;
import com.sandhya.TicketBookingAPI.exception.TicketNotGeneratedException;

@RestControllerAdvice

public class ticketglobalException {
	
	@ExceptionHandler(TicketNotGeneratedException.class)
	public ResponseEntity<ErrorDetail> handleTicketNotGeneratedException(TicketNotGeneratedException t){
		ErrorDetail error = new ErrorDetail(HttpStatus.NOT_FOUND.value(),t.getMessage(),LocalDateTime.now().toString());
		return new ResponseEntity<ErrorDetail>(error,HttpStatus.NOT_FOUND);
	}

	
	@ExceptionHandler(PassengerNotFoundException.class)
	public ResponseEntity<ErrorDetail> handlePassengerNotFoundException(PassengerNotFoundException t){
		ErrorDetail error = new ErrorDetail(HttpStatus.NOT_FOUND.value(),t.getMessage(),LocalDateTime.now().toString());
		return new ResponseEntity<ErrorDetail>(error,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(IllegalStateException.class)
	public ResponseEntity<ErrorDetail> handleIllegalStateException(IllegalStateException t){
		ErrorDetail error = new ErrorDetail(HttpStatus.BAD_REQUEST.value(),t.getMessage(),LocalDateTime.now().toString());
		return new ResponseEntity<ErrorDetail>(error,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetail> handleInternalServorErrorException(Exception t){
		ErrorDetail error = new ErrorDetail(HttpStatus.INTERNAL_SERVER_ERROR.value(),t.getMessage(),LocalDateTime.now().toString());
		return new ResponseEntity<ErrorDetail>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}
