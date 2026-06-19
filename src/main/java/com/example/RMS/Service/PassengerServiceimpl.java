package com.example.RMS.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RMS.Entity.Passenger;
import com.example.RMS.Repository.PassengerRepository;


@Service
public class PassengerServiceimpl implements PassengerService{
	@Autowired
	private PassengerRepository pr;
	

	@Override
	public String addPassenger(Passenger p) {
		// TODO Auto-generated method stub
		pr.save(p);
		return "inserted...";
	}

	@Override
	public List<Passenger> getAllPassengers() {
		// TODO Auto-generated method stub
		return pr.findAll();
	}

	@Override
	public Passenger getPassengerById(int pid) {
		// TODO Auto-generated method stub
	 Passenger p=pr.findById(pid).get();
		return p;
	}

	@Override
	public String updatePassenger(Passenger p, int pid) {
		// TODO Auto-generated method stub
		Passenger p1=pr.findById(pid).get();
		p1.setPid(p.getPid());
		p1.setPname(p.getPname());
		p1.setGender(p.getGender());
		p1.setEmail(p.getEmail());
		p1.setPhno(p.getPhno());
		pr.save(p1);
		return "updated...";
	}

	@Override
	public String deletePassenger(int pid) {
		// TODO Auto-generated method stub
		Passenger p2=pr.findById(pid).get();
		pr.delete(p2);
		return "deleted...";
	}

}
