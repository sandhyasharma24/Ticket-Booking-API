package com.sandhya.TicketBookingAPI.exception;

public class TicketNotGeneratedException extends RuntimeException{
	public TicketNotGeneratedException(String msg) {
		super(msg);
	}
}
