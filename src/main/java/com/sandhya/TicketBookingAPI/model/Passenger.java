package com.sandhya.TicketBookingAPI.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Passenger {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer pId;
	private String name;
	private String arrival;
	private String departure;
	private String dateOfJourney;
	
	public Passenger() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Passenger(Integer pId, String name, String arrival, String departure, String dateOfJourney) {
		super();
		this.pId = pId;
		this.name = name;
		this.arrival = arrival;
		this.departure = departure;
		this.dateOfJourney = dateOfJourney;
	}
	public Integer getpId() {
		return pId;
	}
	public void setpId(Integer pId) {
		this.pId = pId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getArrival() {
		return arrival;
	}
	public void setArrival(String arrival) {
		this.arrival = arrival;
	}
	public String getDeparture() {
		return departure;
	}
	public void setDeparture(String departure) {
		this.departure = departure;
	}
	public String getDateOfJourney() {
		return dateOfJourney;
	}
	public void setDateOfJourney(String dateOfJourney) {
		this.dateOfJourney = dateOfJourney;
	}
	@Override
	public String toString() {
		return "Passenger [pId=" + pId + ", name=" + name + ", arrival=" + arrival + ", departure=" + departure
				+ ", dateOfJourney=" + dateOfJourney + "]";
	}
	
	
}
