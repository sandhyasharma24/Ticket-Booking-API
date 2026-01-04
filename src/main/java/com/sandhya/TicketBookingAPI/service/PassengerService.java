package com.sandhya.TicketBookingAPI.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sandhya.TicketBookingAPI.exception.PassengerNotFoundException;
import com.sandhya.TicketBookingAPI.model.Passenger;
import com.sandhya.TicketBookingAPI.repo.IPassengerRepo;

@Service
public class PassengerService implements IPassengerService {
	@Autowired
	private IPassengerRepo pRepo;

	@Override
	public Passenger savePassenger(Passenger pas) {
		
		return pRepo.save(pas);
	}

	@Override
	public Passenger getPassengerById(Integer Id) {
		// TODO Auto-generated method stub
		
		return pRepo.findById(Id).orElseThrow(()-> new PassengerNotFoundException("Passenger Not found"));
	}
	
	
	

}
