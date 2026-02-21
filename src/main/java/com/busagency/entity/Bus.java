package com.busagency.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="BUS")//Table name in oracle
public class Bus {
	
	//-----------------------
	//Primary Key
	//-------------------------
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@SequenceGenerator(
		    name = "bus_seq_gen",
		    sequenceName = "BUS_SEQ",
		    allocationSize = 1
		)
	private Long id;   //Auto-generated id
	
	//------------------------------
	//Bus Name
	//----------------------------------
	@NotBlank(message="Bus name is required")
	@Size(min=2,max=50,message="Bus name must be 2-50 characters")
	private String name;
	
	//------------------
	//Source city
	//----------------
	@NotBlank(message="Source city is required")
	private String source;
	
	
	//-------------------
	//Destination City
	//---------------------
	@NotBlank(message="Destination city is required")
	private String destination;
	
	//-------------------
	//Number of seats 
	//---------------------
	@Min(value=1,message="Seats must be at least 1")
	private int seats;
	
	//--------------------------
	//Fare
	//--------------------------
	@Positive(message="fare must be positive")
	private double fare;
	
	
	//--------------------------
	//Constructors
	//----------------------------
	public Bus() {
		
	}

	public Bus(Long id,
			@NotBlank(message = "Bus name is required") @Size(min = 2, max = 50, message = "Bus name must be 2-50 characters") String name,
			@NotBlank(message = "Source city is required") String source,
			@NotBlank(message = "Destination city is required") String destination,
			@Min(value = 1, message = "Seats must be at least 1") int seats,
			@Positive(message = "fare must be positive") double fare) {
		super();
		this.id = id;
		this.name = name;
		this.source = source;
		this.destination = destination;
		this.seats = seats;
		this.fare = fare;
	}
    
	//-------------------------
	//Getters and Setters
	//------------------------

	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getSource() {
		return source;
	}


	public void setSource(String source) {
		this.source = source;
	}


	public String getDestination() {
		return destination;
	}


	public void setDestination(String destination) {
		this.destination = destination;
	}


	public int getSeats() {
		return seats;
	}


	public void setSeats(int seats) {
		this.seats = seats;
	}


	public double getFare() {
		return fare;
	}


	public void setFare(double fare) {
		this.fare = fare;
	}

}
