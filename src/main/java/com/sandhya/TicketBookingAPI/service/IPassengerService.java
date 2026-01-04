package com.sandhya.TicketBookingAPI.service;

import com.sandhya.TicketBookingAPI.model.Passenger;

public interface IPassengerService {
	Passenger savePassenger(Passenger pas);
	Passenger getPassengerById(Integer Id);
	
}
