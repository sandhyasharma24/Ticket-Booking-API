package com.sandhya.TicketBookingAPI.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sandhya.TicketBookingAPI.exception.TicketNotGeneratedException;
import com.sandhya.TicketBookingAPI.model.Passenger;
import com.sandhya.TicketBookingAPI.model.Ticket;
import com.sandhya.TicketBookingAPI.repo.ITicketRepo;
@Service
public class TicketService implements ITicketService {
	
	@Autowired
	private ITicketRepo repo;
	@Autowired
	private PassengerService service;

	@Override
	public Ticket bookTicket(Passenger pas) {
		// TODO Auto-generated method stub
		Passenger passenger = service.savePassenger(pas);
		Ticket ticket=new Ticket();
		ticket.setPassenger_Id(passenger.getpId());
		ticket.setStatus("Confirmed");
		ticket.setTicketPrice(1500.0);
		return repo.save(ticket);
	}

	@Override
	public Ticket getTicket(Integer TicketNo) {
		return repo.findById(TicketNo).orElseThrow(()->new TicketNotGeneratedException("ticket not found with id "+TicketNo));
	}

	@Override
	public Ticket cancelTicket(Integer TicketNo) {
		Ticket ticket = getTicket(TicketNo);
		if("Cancelled".equals(ticket.getStatus())) {
		      throw new IllegalStateException("Ticket is already cancelled");
        }

        ticket.setStatus("Cancelled");
        return repo.save(ticket);
		
	}
	

}
