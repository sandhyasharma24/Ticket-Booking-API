package com.sandhya.TicketBookingAPI.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sandhya.TicketBookingAPI.model.Passenger;

public interface IPassengerRepo extends JpaRepository<Passenger,Integer>{

}
