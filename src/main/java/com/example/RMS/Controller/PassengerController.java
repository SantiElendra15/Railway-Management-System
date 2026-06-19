package com.example.RMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RMS.Entity.Passenger;
import com.example.RMS.Service.PassengerServiceimpl;


@RestController
@RequestMapping("/pms")
public class PassengerController {
	@Autowired
	private  PassengerServiceimpl ps;
	
	
	@PostMapping("/addps")
	public String addPassenger(@RequestBody Passenger p) {
		// TODO Auto-generated method stub
		ps.addPassenger(p);
		return "inserted...";
	} 
	@GetMapping("/passengers")
	public List<Passenger> getAllPassengers() {
		// TODO Auto-generated method stub
		return ps.getAllPassengers();
	}

	@GetMapping("/psid/{pid}")
	public Passenger getPassengerById(@PathVariable int pid) {
		// TODO Auto-generated method stub
		return ps.getPassengerById(pid);
	}

	@PutMapping("/update/{pid}")
	public String updatePassenger(@RequestBody Passenger p, @PathVariable int pid) {
		// TODO Auto-generated method stub
		ps.updatePassenger(p, pid);
		return "updated...";
	}

	@DeleteMapping("/delete/{pid}")
	public String deletePassenger(@PathVariable int pid) {
		// TODO Auto-generated method stub
		ps.deletePassenger(pid);
		return "deleted...";
	}
	

}
