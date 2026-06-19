package com.example.RMS.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RMS.Entity.Passenger;
import com.example.RMS.Entity.Train;
import com.example.RMS.Repository.PassengerRepository;
import com.example.RMS.Repository.TrainRepository;

@Service
public class TrainServiceimpl implements TrainService {
	@Autowired
	private TrainRepository tr;
	@Autowired
	private PassengerRepository pr;

	@Override
	public String addTrain(Train t) {
		// TODO Auto-generated method stub
		tr.save(t);
		return "inserted";
	}
	@Override
	public String assignTrainToPassenger(int pid, int Tid) {
		// TODO Auto-generated method stub
		Passenger p1=pr.findById(pid).get();
		Train t1=tr.findById(Tid).get();
		p1.setT(t1);
		List<Passenger>li=new ArrayList<Passenger>();
		li.add(p1);
		t1.setPassenger(li);
		
		tr.save(t1);
		return "assign has done";
	}
	@Override
	public List<Train> getAllTrains() {
		// TODO Auto-generated method stub
		return tr.findAll();
	}

	@Override
	public Train getTrainById(int Tid) {
		// TODO Auto-generated method stub
		return 	tr.findById(Tid).get();
	}

	@Override
	public String updateTrain(Train t, int Tid) {
		// TODO Auto-generated method stub
		Train t2=tr.findById(Tid).get();
		t2.setTid(t.getTid());
		t2.setTrainnumber(t.getTrainnumber());
		t2.setTrainname(t.getTrainname());
		t2.setSource(t.getSource());
		t2.setDestination(t.getDestination());
		tr.save(t2);
		return "updated";
		
	}

	@Override
	public String deleteTrain(int Tid) {
		// TODO Auto-generated method stub
		Train t3=tr.findById(Tid).get();
		tr.delete(t3);
		return "deleted";
	}

	
	
	

}
