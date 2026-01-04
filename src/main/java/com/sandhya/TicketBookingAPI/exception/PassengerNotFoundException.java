package com.sandhya.TicketBookingAPI.exception;

public class PassengerNotFoundException extends RuntimeException {
	public PassengerNotFoundException(String message) {
        super(message);
    }
}
