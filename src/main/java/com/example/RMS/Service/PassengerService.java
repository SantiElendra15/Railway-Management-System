package com.example.RMS.Service;

import java.util.List;

import com.example.RMS.Entity.Passenger;

public interface PassengerService {
	
	String addPassenger(Passenger p);
	List<Passenger> getAllPassengers();
	Passenger getPassengerById(int pid);
	String updatePassenger(Passenger p,int pid);
	String deletePassenger(int pid);


}
