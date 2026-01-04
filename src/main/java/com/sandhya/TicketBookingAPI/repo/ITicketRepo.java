package com.sandhya.TicketBookingAPI.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sandhya.TicketBookingAPI.model.Ticket;
@Repository
public interface ITicketRepo extends JpaRepository<Ticket,Integer> {

}
