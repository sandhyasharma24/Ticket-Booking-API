package com.sandhya.TicketBookingAPI.service;

import com.sandhya.TicketBookingAPI.model.Passenger;
import com.sandhya.TicketBookingAPI.model.Ticket;

public interface ITicketService {
	Ticket bookTicket(Passenger pas);
	Ticket getTicket(Integer TicketNo);
	Ticket cancelTicket(Integer TicketNo);

}
