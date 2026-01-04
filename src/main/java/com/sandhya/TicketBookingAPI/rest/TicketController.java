package com.sandhya.TicketBookingAPI.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sandhya.TicketBookingAPI.model.Passenger;
import com.sandhya.TicketBookingAPI.model.Ticket;
import com.sandhya.TicketBookingAPI.service.TicketService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/tickets")
@Tag(name = "Ticket Booking API", description = "Ticket booking operations")
public class TicketController {

    @Autowired
    private TicketService service;

    // 1️⃣ BOOK TICKET
    @PostMapping("/book")
    @Operation(
        summary = "Book a ticket",
        description = "Books a ticket using passenger information"
    )
    public ResponseEntity<Ticket> bookTicket(
            @RequestBody Passenger passenger) {

        Ticket ticket = service.bookTicket(passenger);
        return new ResponseEntity<>(ticket, HttpStatus.CREATED);
    }

    // 2️⃣ GET TICKET
    @GetMapping("/{ticketNo}")
    @Operation(
        summary = "Get ticket",
        description = "Fetch ticket using ticket number"
    )
    public ResponseEntity<Ticket> getTicket(
            @PathVariable Integer ticketNo) {

        Ticket ticket = service.getTicket(ticketNo);
        return ResponseEntity.ok(ticket);
    }

    // 3️⃣ CANCEL TICKET
    @PutMapping("/cancel/{ticketNo}")
    @Operation(
        summary = "Cancel ticket",
        description = "Cancel ticket using ticket number"
    )
    public ResponseEntity<Ticket> cancelTicket(
            @PathVariable Integer ticketNo) {

        Ticket ticket = service.cancelTicket(ticketNo);
        return ResponseEntity.ok(ticket);
    }
}
