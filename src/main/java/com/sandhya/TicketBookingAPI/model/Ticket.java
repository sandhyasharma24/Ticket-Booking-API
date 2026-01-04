package com.sandhya.TicketBookingAPI.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ticket {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer ticketNumber;
	private String status;
	private Double ticketPrice;
	private Integer Passenger_Id;
	
	
	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Ticket(String status, Double ticketPrice, Integer Passenger_Id) {
		super();
		this.status = status;
		this.ticketPrice = ticketPrice;
		this.Passenger_Id=Passenger_Id;

	}
	public Integer getTicketNumber() {
		return ticketNumber;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Double getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(Double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	public Integer getPassenger_Id() {
		return Passenger_Id;
	}
	public void setPassenger_Id(Integer passenger_Id) {
		Passenger_Id = passenger_Id;
	}
	@Override
	public String toString() {
		return "Ticket [ticketNumber=" + ticketNumber + ", status=" + status + ", ticketPrice=" + ticketPrice
				+ ", Passenger_Id=" + Passenger_Id + "]";
	}
	
	
}
